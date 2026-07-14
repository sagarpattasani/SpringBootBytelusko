package com.sagar.FirstSpringWebAppp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Passanger {
	@Id
	private Integer id;
	private String name;
	private String departure;
	private String arival;
	private String dateOfJourny;
	public Passanger(Integer id, String name, String departure, String arival, String dateOfJourny) {
		super();
		this.id = id;
		this.name = name;
		this.departure = departure;
		this.arival = arival;
		this.dateOfJourny = dateOfJourny;
	}
	public Passanger() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Passanger [id=" + id + ", name=" + name + ", departure=" + departure + ", arival=" + arival
				+ ", dateOfJourny=" + dateOfJourny + "]";
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDeparture() {
		return departure;
	}
	public void setDeparture(String departure) {
		this.departure = departure;
	}
	public String getArival() {
		return arival;
	}
	public void setArival(String arival) {
		this.arival = arival;
	}
	public String getDateOfJourny() {
		return dateOfJourny;
	}
	public void setDateOfJourny(String dateOfJourny) {
		this.dateOfJourny = dateOfJourny;
	}
	

}
