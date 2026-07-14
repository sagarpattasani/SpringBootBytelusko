package com.sagar.BatchProcessingApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Costumer {
	@Id
	private Integer id;
	private String name;
	private String	email;
	private Integer age;
	
	private String  city;
	private Integer salary;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Costumer [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + ", city=" + city
				+ ", salary=" + salary + "]";
	}
	public Costumer(Integer id, String name, String email, Integer age, String city, Integer salary) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.age = age;
		this.city = city;
		this.salary = salary;
	}
	public Costumer() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
