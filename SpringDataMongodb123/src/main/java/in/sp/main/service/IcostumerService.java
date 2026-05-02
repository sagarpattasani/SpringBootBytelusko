package in.sp.main.service;

import java.util.List;

import in.sp.main.dto.CostumerDto;
import in.sp.main.model.Costumer;

public interface IcostumerService {
	
	
	    public String registerCustomer(  CostumerDto dto);
	    public List<Costumer> findAllCustomers();
	    public String removeDocument(String id);  
	}


