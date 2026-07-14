package com.sagar.FirstSpringWebAppp.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"sb","boot"})// we can give more or one name of profile 
public class SpringBoot implements Icource{
	public SpringBoot() {
		
		System.out.println("SpringBoot bean created");
	}


	@Override
	public Boolean getTheCource(Double amount) {
		System.out.println("SpringBoot cource purchased and amount paid is " +amount);
		return true;
	}

}
