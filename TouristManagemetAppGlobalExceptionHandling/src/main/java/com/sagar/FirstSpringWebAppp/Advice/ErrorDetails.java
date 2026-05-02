package com.sagar.FirstSpringWebAppp.Advice;

import java.time.LocalTime;

public class ErrorDetails {
	private String statuscode;
	private String msg;
	private LocalTime dateTime;
	public String getStatuscode() {
		return statuscode;
	}
	public void setStatuscode(String statuscode) {
		this.statuscode = statuscode;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public LocalTime getDateTime() {
		return dateTime;
	}
	public void setDateTime(LocalTime dateTime) {
		this.dateTime = dateTime;
	}
	@Override
	public String toString() {
		return "ErrorDetails [statuscode=" + statuscode + ", msg=" + msg + ", dateTime=" + dateTime + "]";
	}
	public ErrorDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ErrorDetails(String statuscode, String msg, LocalTime dateTime) {
		super();
		this.statuscode = statuscode;
		this.msg = msg;
		this.dateTime = dateTime;
	}
	

}
