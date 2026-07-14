package com.sagar.FirstSpringWebAppp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Telusko {
	
	
	@Autowired
private 	ITouristService service;
	
	public Telusko() {
		
		System.out.println("telusko bean created ");
	}

}
