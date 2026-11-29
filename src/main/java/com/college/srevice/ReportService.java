package com.college.srevice;

import java.util.List;

import com.college.dao.ReportDao;
import com.college.model.FeedbackRecord;
import com.college.model.Report;

public class ReportService {

    private static final int LATE_MINUTES = 5;          
    private static final double FREQUENT_PERCENT = 50;  

    private ReportDao dao = new ReportDao();

    public List<Report> getWeeklyReport() {

        List<Report> rows = dao.getReportInfo();        // rows come sorted by route_id

        int i = 0;                                      // i = first row of the current route
        while (i < rows.size()) {

            String routeId = rows.get(i).getRoute_id();

            int j = i;                                  // j walks to the end of this route
            int sum = 0;
            int late = 0;

            while (j < rows.size() && rows.get(j).getRoute_id().equals(routeId)) {
                int d = rows.get(j).getDelay();
                sum += d;
                if (d > LATE_MINUTES) {
                    late++;
                }
                j++;
            }

            int count = j - i;                          // number of trips of this route
            double avg = (double) sum / count;
            boolean frequent = late * 100.0 / count >= FREQUENT_PERCENT;

            for (int k = i; k < j; k++) {               // write the result on each row of the route
                rows.get(k).setAvg_delay(avg);
                rows.get(k).setFrequently_delayed(frequent);
            }

            i = j;                                      // jump to the next route
        }
        return rows;
    }
    public List<FeedbackRecord> getFeedback() {
        return dao.getFeedbackRecords();
    }
}
