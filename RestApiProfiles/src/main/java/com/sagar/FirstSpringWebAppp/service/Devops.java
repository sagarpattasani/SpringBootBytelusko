package com.sagar.FirstSpringWebAppp.service;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Primary
@Profile("devops")// prifile dominate primary
public class Devops implements Icource {
	public Devops() {
		
		System.out.println("devops bean created");
	}

	@Override
	public Boolean getTheCource(Double amount) {
		System.out.println("devops cource purchased and amount paid is " +amount);
		return true;
	}

}
