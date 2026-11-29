package com.college.servlet;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.model.FeedbackRecord;
import com.college.model.Report;
import com.college.srevice.ReportService;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@WebServlet("/report")
public class ReportServlet extends HttpServlet {

    // at least this many different days must have trips (use 1 only while testing)
    private static final int MIN_DAYS = 1;

    private static final Font TITLE  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
    private static final Font LABEL  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
    private static final Font BOLD9  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
    private static final Font TEXT9  = FontFactory.getFont(FontFactory.HELVETICA, 9);
    private static final Font TEXT10 = FontFactory.getFont(FontFactory.HELVETICA, 10);
    private static final Font LATE9  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Font.NORMAL, Color.RED);
    private static final Font RED10  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Font.NORMAL, Color.RED);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // 1. only a logged-in admin can download the report
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin_name") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. load the rows (delay, average and flag are already calculated by the service)
        ReportService service = new ReportService();
        List<Report> rows = service.getWeeklyReport();
        List<FeedbackRecord> feedback = service.getFeedback();

        // 3. nothing found in the last 5 days
        if (rows.isEmpty()) {
            session.setAttribute("error", "No trips were found in the last 5 days.");
            response.sendRedirect("admin.jsp");
            return;
        }

        // 4. count the distinct days that have trips
        Set<String> days = new HashSet<>();
        for (Report r : rows) {
            days.add(r.getTrip_date());
        }
        if (days.size() < MIN_DAYS) {
            session.setAttribute("error", "Report needs trips on at least " + MIN_DAYS
                    + " different days. Found: " + days.size());
            response.sendRedirect("admin.jsp");
            return;
        }

        String period = LocalDate.now().minusDays(4) + "  to  " + LocalDate.now();

        // 5. build the PDF in memory (so an error can never send a half-written file)
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document doc = new Document(PageSize.A4, 36, 36, 40, 40);
        try {
            PdfWriter.getInstance(doc, out);
            doc.open();

            String currentRoute = null;
            PdfPTable table = null;

            for (Report r : rows) {

                if (!r.getRoute_id().equals(currentRoute)) {          // a new route starts
                	 if (table != null) {
                         doc.add(table);                                // finish the previous route
                         addFeedback(doc, feedback, currentRoute);      // its feedback
                         doc.newPage();                                 // each route on its own page
                     }
                    currentRoute = r.getRoute_id();

                    // page heading and what this page is
                    doc.add(new Paragraph("Weekly Transport Performance Report", TITLE));
                    Paragraph about = new Paragraph(
                            "Route-wise delay report. It compares the actual arrival time of each bus "
                            + "with its scheduled time for the last 5 days (" + period + ").", TEXT10);
                    about.setSpacingBefore(4);
                    about.setSpacingAfter(14);
                    doc.add(about);

                    // small summary: route id, route name, average delay, frequently delayed or not
                    PdfPTable summary = newTable("Route ID", "Route Name",
                                                 "Average Delay (min)", "Frequently Delayed?");
                    summary.addCell(cell(r.getRoute_id(), TEXT10));
                    summary.addCell(cell(r.getRoute_name(), TEXT10));
                    summary.addCell(cell(String.format("%.1f", r.getAvg_delay()), TEXT10));
                    summary.addCell(cell(r.isFrequently_delayed() ? "Yes" : "No",
                                         r.isFrequently_delayed() ? RED10 : TEXT10));
                    doc.add(summary);

                    Paragraph label = new Paragraph("Trip records (last 5 days)", LABEL);
                    label.setSpacingBefore(16);
                    label.setSpacingAfter(4);
                    doc.add(label);

                    table = newTable("Bus", "Date", "Arrival", "Scheduled", "Delay (min)");
                }

                table.addCell(cell(r.getBus_id(), TEXT9));
                table.addCell(cell(r.getTrip_date(), TEXT9));
                table.addCell(cell(r.getArrival(), TEXT9));
                table.addCell(cell(r.getScheduled(), TEXT9));
                table.addCell(cell(String.valueOf(r.getDelay()),
                                   r.getDelay() > 5 ? LATE9 : TEXT9));
            }
            if (table != null) {
                doc.add(table);                                        // the last route's table
                addFeedback(doc, feedback, currentRoute);              // the last route's feedback
            }
            doc.close();

        } catch (RuntimeException e) {
            e.printStackTrace();                                       // the real error shows in the console
            throw new IOException(e);
        }

        // 6. only now set the headers and send the finished PDF
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=weekly_report.pdf");
        response.setContentLength(out.size());
        response.getOutputStream().write(out.toByteArray());
    }

    private PdfPTable newTable(String... headers) {
        PdfPTable t = new PdfPTable(headers.length);
        t.setWidthPercentage(100);
        for (String h : headers) {
            PdfPCell c = new PdfPCell(new Phrase(h, BOLD9));
            c.setBackgroundColor(new Color(219, 228, 243));
            c.setPadding(5);
            t.addCell(c);
        }
        t.setHeaderRows(1);
        return t;
    }

    private PdfPCell cell(String text, Font font) {
        PdfPCell c = new PdfPCell(new Phrase(text == null ? "" : text, font));
        c.setPadding(5);
        c.setVerticalAlignment(Element.ALIGN_MIDDLE);
        return c;
    }
    
    private void addFeedback(Document doc, List<FeedbackRecord> feedback, String routeId)
            throws DocumentException {

        Paragraph label = new Paragraph("Student feedback (last 5 days)", LABEL);
        label.setSpacingBefore(16);
        label.setSpacingAfter(4);
        doc.add(label);

        PdfPTable fb = newTable("Student ID", "Bus ID", "Date", "Rating", "Feedback");
        fb.setWidths(new float[] { 1.6f, 1.6f, 1.8f, 1f, 6f });

        int count = 0;
        for (FeedbackRecord f : feedback) {
            if (routeId.equals(f.getRoute_id())) {          // only this route's feedback
                fb.addCell(cell(f.getStudent_id(), TEXT9));
                fb.addCell(cell(f.getBus_id(), TEXT9));
                fb.addCell(cell(f.getFb_date(), TEXT9));
                fb.addCell(cell(String.valueOf(f.getRating()), TEXT9));
                fb.addCell(cell(f.getFeedback_message(), TEXT9));
                count++;
            }
        }

        if (count == 0) {
            doc.add(new Paragraph("No feedback was submitted for this route.", TEXT9));
        } else {
            doc.add(fb);
        }
    }
}