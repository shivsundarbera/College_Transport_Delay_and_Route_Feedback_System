package com.college.model;

public class FeedbackRecord {

    private String route_id;
    private String route_name;
    private String student_id;
    private String bus_id;
    private String fb_date;
    private int rating;
    private String feedback_message;

    public String getRoute_id() { return route_id; }
    public void setRoute_id(String route_id) { this.route_id = route_id; }

    public String getRoute_name() { return route_name; }
    public void setRoute_name(String route_name) { this.route_name = route_name; }

    public String getStudent_id() { return student_id; }
    public void setStudent_id(String student_id) { this.student_id = student_id; }

    public String getBus_id() { return bus_id; }
    public void setBus_id(String bus_id) { this.bus_id = bus_id; }

    public String getFb_date() { return fb_date; }
    public void setFb_date(String fb_date) { this.fb_date = fb_date; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getFeedback_message() { return feedback_message; }
    public void setFeedback_message(String feedback_message) { this.feedback_message = feedback_message; }
}