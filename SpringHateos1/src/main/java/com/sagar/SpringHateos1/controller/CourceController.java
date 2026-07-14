package com.sagar.SpringHateos1.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.SpringHateos1.model.Cource;

@RestController
public class CourceController {
	
	@GetMapping("/cource-info")
	public ResponseEntity<Cource> getCourceInfo(){
		Cource cource= new Cource(1,"devops",999.2);
		Link link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder
				.methodOn(CourceController.class)
				.getAllCourceInfo())
				.withRel("get all cources");
		
				cource.add(link);
	// Creates a link for the "getAllCourceInfo()" API and sends that link along with the course data.
				
				
				
				
		return new  ResponseEntity<Cource> (cource,HttpStatus.OK);
	}
	
	
	@GetMapping("/all-cource-info")
	public ResponseEntity<List> getAllCourceInfo(){
		Cource coure1= new Cource(1,"devops ",999.2);
		Cource coure2= new Cource(2,"java",999.2);
		Cource coure3= new Cource(3,"AWS",999.2);
		List<Cource> cources= new ArrayList<>();
		
		cources.add(coure1);
		cources.add(coure2);
		cources.add(coure3);
		
	
		return new  ResponseEntity<List> (cources,HttpStatus.OK);
	}
	
	
	

}
