package com.sagar.FirstSpringWebAppp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.sagar.FirstSpringWebAppp.service.Icource;

@SpringBootApplication
public class RestApp1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext conatiner = SpringApplication.run(RestApp1Application.class, args);
//		Icource cource=conatiner.getBean(Icource.class);
//		cource.getTheCource(555.45);
//		
	}

}
