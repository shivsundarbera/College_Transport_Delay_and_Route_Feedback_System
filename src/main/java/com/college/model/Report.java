package com.college.model;

public class Report {
	
	private String route_id;
	private String route_name;
	private String bus_id;
	private String trip_date;
	private String arrival;
	private String scheduled;
	private int delay;
	private double avg_delay;
	private boolean frequently_delayed;
	
	public String getRoute_name() {
		return route_name;
	}
	public void setRoute_name(String route_name) {
		this.route_name = route_name;
	}
	public String getBus_id() {
		return bus_id;
	}
	public void setBus_id(String bus_id) {
		this.bus_id = bus_id;
	}
	public String getTrip_date() {
		return trip_date;
	}
	public void setTrip_date(String trip_date) {
		this.trip_date = trip_date;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public String getScheduled() {
		return scheduled;
	}
	public void setScheduled(String scheduled) {
		this.scheduled = scheduled;
	}
	public int getDelay() {
		return delay;
	}
	public void setDelay(int delay) {
		this.delay = delay;
	}
	public double getAvg_delay() {
		return avg_delay;
	}
	public void setAvg_delay(double avg_delay) {
		this.avg_delay = avg_delay;
	}
	public boolean isFrequently_delayed() {
		return frequently_delayed;
	}
	public void setFrequently_delayed(boolean frequently_delayed) {
		this.frequently_delayed = frequently_delayed;
	}
	public String getRoute_id() {
		return route_id;
	}
	public void setRoute_id(String route_id) {
		this.route_id = route_id;
	}

}
