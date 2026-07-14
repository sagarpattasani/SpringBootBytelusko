package com.saga.TicketBookingWebAppBYMeAgain.model;

public class Ticket {

	private Integer ticketNumber;
	private String status;
	private Double ticketPrice;
	private String name;
	private String deparature;
	private String arrival;
	private String dateOfJourny;


	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Ticket(Integer ticketNumber, String status, Double ticketPrice, String name, String deparature, String arrival,
			String dateOfJourny) {
		super();
		this.ticketNumber = ticketNumber;
		this.status = status;
		this.ticketPrice = ticketPrice;
		this.name = name;
		this.deparature = deparature;
		this.arrival = arrival;
		this.dateOfJourny = dateOfJourny;
	}
	@Override
	public String toString() {
		return "Ticket [ticketNumber=" + ticketNumber + ", status=" + status + ", ticketPrice=" + ticketPrice + ", name="
				+ name + ", deparature=" + deparature + ", arrival=" + arrival + ", dateOfJourny=" + dateOfJourny + "]";
	}
	public Integer getTicketNumber() {
		return ticketNumber;
	}
	public void setTicketNumber(Integer ticketNumber) {
		this.ticketNumber = ticketNumber;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDeparature() {
		return deparature;
	}
	public void setDeparature(String deparature) {
		this.deparature = deparature;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public String getDateOfJourny() {
		return dateOfJourny;
	}
	public void setDateOfJourny(String dateOfJourny) {
		this.dateOfJourny = dateOfJourny;
	}

	}


