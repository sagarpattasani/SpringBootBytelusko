 package com.sagar.FirstSpringWebAppp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.model.Tourist;
import com.sagar.FirstSpringWebAppp.service.ITouristService;
import com.sagar.FirstSpringWebAppp.service.exception.TouristNotFoundException;

@RestController
public class TouristController {
	
	
	public TouristController() {
		
		
		System.out.println("TouristController bean created ");
	}
	//@Autowired
	private ITouristService service;
	
	@PostMapping("/regTourlist")
	public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist){
		
		String response=service.regissterTourist(tourist);
		return new ResponseEntity<String> (response,HttpStatus.CREATED);
		
		
	}
	
	@GetMapping("/getTorist/{id}")
	public ResponseEntity<?> getTourist(@PathVariable("id") Integer id ){
		
		try {
			Tourist tourist= service.fetchTouristById(id);
			return new ResponseEntity<Tourist>(tourist,HttpStatus.OK);
			
		}
		catch(TouristNotFoundException e) {
		

		return new ResponseEntity<String> (e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
		
	}
	
	
	@GetMapping("/getAllTorist")
	public ResponseEntity<?> getAllTourist( ){
		
		try {
			List<Tourist> tourist= service.fetchAllTourListInfo();
			
			
			return new ResponseEntity<List>(tourist,HttpStatus.OK);
			
		}
		catch(Exception e) {
		

		return new ResponseEntity<String> ("some problem fetch ",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
		
		
	}
	
	@PutMapping("/updateTorist")
	public ResponseEntity<?> updateTourist(	@RequestBody Tourist tourist){
		

		
		try {
			String status=service.upadteTheTouristInfo(tourist);
			
			
			return new ResponseEntity<String>(status,HttpStatus.OK);
			
		}
		catch(Exception e) {
		

		return new ResponseEntity<String> (e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
		
	}
	
	
	@PatchMapping("/updateTorisbudget/{id}/{budget}")
	public ResponseEntity<?> updateTourist(@PathVariable("id") Integer id,@PathVariable("budget") Double budget){
		
		try {
			String status=service.updateTouristBudget(id, budget);
			
			
			return new ResponseEntity<String>(status,HttpStatus.OK);
			
		}
		catch(Exception e) {
		

			return new ResponseEntity<String> (e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
		
		@DeleteMapping("/DeleteTorisbudget/{id}")
		public ResponseEntity<String> updateTourist(@PathVariable("id") Integer id){
			
			try {
				String status=service.deleteTouristInfoById(id);
				
				
				
				return new ResponseEntity<String>(status,HttpStatus.OK);
				
			}
			catch(Exception e) {
			

			return new ResponseEntity<String> (e.getMessage(),HttpStatus.BAD_REQUEST);
			}
		
		
		
		}
	

}
