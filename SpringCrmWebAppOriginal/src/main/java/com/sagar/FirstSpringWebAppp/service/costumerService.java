package com.sagar.FirstSpringWebAppp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sagar.FirstSpringWebAppp.model.Customer;
import com.sagar.FirstSpringWebAppp.repo.IcostumerRepo;
@Service
public class costumerService implements IcostumerService {
	
	@Autowired
	private IcostumerRepo repo;

	@Override
	public List<Customer> getcostumerInfo() {
		// TODO Auto-generated method stub
		return (List<Customer>) repo.findAll();
	}

	@Override
	public void RegisterCostumer(Customer customer) {

            repo.save(customer);
	}

	@Override
	public Customer fetchCxById(Integer id) {
	Optional<Customer> optional=repo.findById(id);
	
		return optional.get();
	}

	@Override
	public void deleteCxRecord(Integer id) {
		repo.deleteById(id);
		
	}

}
