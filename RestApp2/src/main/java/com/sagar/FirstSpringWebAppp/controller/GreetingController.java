package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.service.IGreetings;

//@Controller+@ResponseBody=@RestController
@RestController
@RequestMapping("api1")
public class GreetingController {
	
	@Autowired
	private IGreetings greetings;
	
	
	
	@GetMapping("/greet")
//	@ResponseBody we didnot use if i use @RestController in class it is automatically knownas rest controller 
	public ResponseEntity<String>  getWishes(){
		String res=greetings.generateWish("sagar");
		return new ResponseEntity<>(res,HttpStatus.OK);
		
		
		
		
	}
	
	@GetMapping("/greet2")
	@ResponseBody
	public String getWishes2(){
		String res=greetings.generateWish("sagar");
		return res;
		
		
		
		
		
	}
 	

}
