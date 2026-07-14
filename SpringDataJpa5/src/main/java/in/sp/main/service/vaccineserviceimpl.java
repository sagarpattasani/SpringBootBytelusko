package in.sp.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.repo.Ivaccinerepo;
import in.sp.main.view.ResultView1;

@Service
public class vaccineserviceimpl implements IVaccineService {
	
	private Ivaccinerepo repo;
	
@Autowired
	public void setRepo(Ivaccinerepo repo) {
		this.repo = repo;
	}

@Override
public List<ResultView1> fetchByCost(Double cost) {
	// TODO Auto-generated method stub
	return repo.findByCostLessThan(cost);
	
	/* i have no logic write for the findByCostLessThan give from my database for vaccine 
	it is already spring devlop if i use lessthan keyword then it is less amount of what you want
	here vaccine cost if another devloper have another class which he want print less than 
	age of poples etc pring frim specfic rows but it is staically we acces we havee dynamically means if 
	i some time need 2 or may be 5 or may br 3 rows of my data base then we use the dynamic projection


*/



		
	
}}


