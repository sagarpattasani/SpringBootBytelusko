package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.model.Cource;

@RestController
public class CourceController {
	
	@PostMapping(value="/add-cource",consumes= {"application/xml","application/json"} )
	/*
	  
	  consumes={"application/xml","application/json"}
	 
	This means: "This endpoint will accept the request body in either XML or JSON format — whichever the client sends."
	
	*/
	public ResponseEntity<String> addCourceInfo(@RequestBody Cource cource  ){
		
		
		System.out.println(cource);
		String msg="cource info added";
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
		
	}
	
	
	@GetMapping(value="/get-cource",produces = {"application/xml","application/json"} )
	public ResponseEntity<Cource> addCourceInfo(  ){
		
		
		Cource cource= new Cource(1,"devops"," 4 months",9999);
		
		return new ResponseEntity<Cource>(cource,HttpStatus.OK);
		
	}

}
