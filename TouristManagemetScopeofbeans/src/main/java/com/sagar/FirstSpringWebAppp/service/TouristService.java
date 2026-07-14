package com.sagar.FirstSpringWebAppp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.sagar.FirstSpringWebAppp.dao.IToristRepo;
import com.sagar.FirstSpringWebAppp.model.Tourist;
import com.sagar.FirstSpringWebAppp.service.exception.TouristNotFoundException;
@Service

//@Scope("singleton")//default scope of evry bean egger loading  and create one time bean only if objects are called 2 or more than 2 
//@Scope("prototype")//lazy loading  // create that many  time bean how many times objects are autowired
//@Scope("session")//lazy loading // create one time bean only if objects are called 2 or more than 2  request called 
//@Scope("request")// lazy loading // create that many  time bean how many times objects are  http request called 
public class TouristService implements ITouristService {
	public  TouristService() {
		
		System.out.println(" TouristService bean created  ");
	}
	
	@Autowired
	private IToristRepo repo;
	

	@Override
	public String regissterTourist(Tourist tourist) {
		
		Tourist tour = repo.save(tourist);
		
		return "Tourist Info Registerd with id " +tour.getId();
	}	

	@Override
	public Tourist fetchTouristById(Integer id) throws TouristNotFoundException {

		
		
		Optional< Tourist> optional = repo.findById(id);
		if(optional.isPresent())
			return optional.get();
		else throw new TouristNotFoundException("tourist with given id not found");	
		
	}

	@Override
	public List<Tourist> fetchAllTourListInfo() {
	
		return repo.findAll();
	}

	@Override
	public String upadteTheTouristInfo(Tourist tourist) {
	
		Optional< Tourist> optional=repo.findById(tourist.getId());
		if(optional.isPresent()) {
	
		repo.save(tourist);
		return "tourist succesfully updated";
			
		}
		else {
			
			throw new TouristNotFoundException("tourist with given id not found ");
			
		}
		
	}

	@Override
	public String updateTouristBudget(Integer id, Double budget) {
		Optional<Tourist> optional=repo.findById(id);
		if(optional.isPresent()) {
		Tourist tourist = optional.get();
		tourist.setBudget(budget);
		repo.save(tourist);
		return "tourist succesfully updated";
			
		}
		else {
			
			throw new TouristNotFoundException("tourist with given id not found ");
			
		}
	}

	@Override
	public String deleteTouristInfoById(Integer id) {
		
		Optional< Tourist> optional=repo.findById(id);
		if(optional.isPresent()) {
		
		repo.deleteById(id);
		return "tourist succesfully deleted" +id;
			
		}
		else {
			
			throw new TouristNotFoundException("tourist with given id not found  fot deletion ");
			
		}
	}
}
