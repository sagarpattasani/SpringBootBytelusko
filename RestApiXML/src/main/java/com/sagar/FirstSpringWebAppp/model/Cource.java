package com.sagar.FirstSpringWebAppp.model;

public class Cource {
	private Integer id;
	private String  cource;
	private String duration;
	 private Integer cost;
	 
	 
	 public Integer getId() {
		 return id;
	 }
	 public void setId(Integer id) {
		 this.id = id;
	 }
	 public String getCource() {
		 return cource;
	 }
	 public void setCource(String cource) {
		 this.cource = cource;
	 }
	 public String getDuration() {
		 return duration;
	 }
	 public void setDuration(String duration) {
		 this.duration = duration;
	 }
	 public Integer getCost() {
		 return cost;
	 }
	 public void setCost(Integer cost) {
		 this.cost = cost;
	 }
	 
	 public Cource(Integer id, String cource, String duration, Integer cost) {
		super();
		this.id = id;
		this.cource = cource;
		this.duration = duration;
		this.cost = cost;
	 }
	 
	 public Cource() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 
	 
	 @Override
	 public String toString() {
		return "Cource [id=" + id + ", cource=" + cource + ", duration=" + duration + ", cost=" + cost + "]";
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 

}
