package com.sagar.SpringHateos1.model;
import org.springframework.hateoas.RepresentationModel;


public class Cource extends RepresentationModel{
	private Integer cid;
	 private String name;
	 private Double cost;
	 @Override
	 public String toString() {
		return "Cource [cid=" + cid + ", name=" + name + ", cost=" + cost + "]";
	 }
	 public Cource(Integer cid, String name, Double cost) {
		super();
		this.cid = cid;
		this.name = name;
		this.cost = cost;
	 }
	 public Cource() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public Integer getCid() {
		 return cid;
	 }
	 public void setCid(Integer cid) {
		 this.cid = cid;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public Double getCost() {
		 return cost;
	 }
	 public void setCost(Double cost) {
		 this.cost = cost;
	 }
	
	
	

}
