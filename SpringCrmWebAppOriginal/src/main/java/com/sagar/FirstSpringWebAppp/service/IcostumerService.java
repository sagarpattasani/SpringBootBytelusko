
package com.sagar.FirstSpringWebAppp.service;

import java.util.List;

import com.sagar.FirstSpringWebAppp.model.Customer;

public interface IcostumerService {
	public List<Customer> getcostumerInfo();
	public void RegisterCostumer( Customer customer);
	public Customer fetchCxById(Integer id);
	public void deleteCxRecord(Integer id );

}
