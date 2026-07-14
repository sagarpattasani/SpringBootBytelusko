package in.sp.main.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vaccine 
{
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	private String vacciename;
	private String vaccineCompany;
	private Double cost;
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getVacciename() {
		return vacciename;
	}
	public void setVacciename(String vacciename) {
		this.vacciename = vacciename;
	}
	public String getVaccineCompany() {
		return vaccineCompany;
	}
	public void setVaccineCompany(String vaccineCompany) {
		this.vaccineCompany = vaccineCompany;
	}
	public Double getCost() {
		return cost;
	}
	public void setCost(Double cost) {
		this.cost = cost;
	}
	public Vaccine() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Vaccine( String vacciename, String vaccineCompany, Double cost) {
		
		this.vacciename = vacciename;
		this.vaccineCompany = vaccineCompany;
		this.cost = cost;
	}
	
	
	@Override
	public String toString() {
		return "Vaccine [id=" + id + ", vacciename=" + vacciename + ", vaccineCompany=" + vaccineCompany + ", cost="
				+ cost + "]";
	}
	
	
	

}
