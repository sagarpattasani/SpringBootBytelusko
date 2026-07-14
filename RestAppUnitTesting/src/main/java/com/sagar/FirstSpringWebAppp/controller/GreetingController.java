package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.model.Student;
import com.sagar.FirstSpringWebAppp.service.IGreetings;


@RestController

public class GreetingController {
	
	@Autowired
	private IGreetings greetings;
	
	
	
	@GetMapping("/greet")
	@ResponseBody
	public ResponseEntity<String>  getWishes(){
		String res=greetings.generateWish("sagar");
		return new ResponseEntity<>(res,HttpStatus.OK);
		
		
		
		
	}
	
	@PostMapping("/add")
	
	public ResponseEntity<String> addStudent(@RequestBody Student data){
		
		System.out.println(data);
		Boolean status=greetings.addStudent(data);
		
		if (status)
		{
			
			String msg="student data added";
			return new ResponseEntity<String>(msg,HttpStatus.OK);
		}
		else {
			String msg="student not  data added";
			return new ResponseEntity<String>(msg,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	
	

 	

	}}
