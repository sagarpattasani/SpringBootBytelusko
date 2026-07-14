package in.sp.springBoot.service;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Sagar {
	
	
	{
		System.out.println("java  intialize block");
	}
	
	static {
	System.out.println("static block");
	}
	
	public Sagar() {
		System.out.println("sgar constructor");
	}
	
	
	@PreDestroy
	public void init() {// after object creation it will be automatically execute 
		System.out.println("init block");
	}
	
	
	 @PostConstruct
	public void init2() {  // after object destroyed  it will be automatically execute 
		System.out.println("init2  block");
	}


}
