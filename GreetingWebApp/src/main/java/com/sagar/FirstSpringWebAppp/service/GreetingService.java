package com.sagar.FirstSpringWebAppp.service;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service

public class GreetingService implements IGreetings {
	@Autowired
	private LocalTime time;
	

	@Override
	public String generateWish(String name) {
	
		
		
		int hour=time.getHour();
		if(hour<12)
			return "good morning "+name;
		
		else if(hour<16)
			return "good afternoon "+name;
		else if(hour<20)
			return "good evening "+name;
		else 
			return "good night "+name;
		
	
		
	}

}
