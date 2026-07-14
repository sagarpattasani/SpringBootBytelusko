package com.sagar.SecurityProject1.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.SecurityProject1.model.Alien;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class AlienController {
	List<Alien> list=new ArrayList<Alien>(List.of(new Alien(1,"sagar","bbsr"),
			new Alien(2,"alok","bbsr"),
			new Alien(3,"ashish","bbsr")
		
			
			));
	@GetMapping("/get-aliens") 
//if we use security dependancy in our project then if we want to acces it then we enter a username and ppasword
//the password give default in console and if we enter it then we acces the our request and the user name by deafultly user
	public List<Alien> getAlien(){
		return list;
		
		
	}
	
	@PostMapping("/add-aliens")
	// In Spring Security:
	// - GET requests can be accessed without a password if configured with permitAll().
	// - POST, PUT, and DELETE requests require authentication because they modify data.

	public void addAlien(@RequestBody Alien alien) {
		list.add(alien);
		System.out.println(list);
		
	}
	
	@GetMapping("/get-info")
	// session id is same for all the request after login user name and password for @GetMapping("/get-info")
	// 	if session id  is   ABC123XYZ then it is same for @GetMapping("/get-moreinfo")
	
	public String getCourceInfo(HttpServletRequest request) {
		return "telusko launched devops with Aws Cource from scarch"+request.getSession().getId();
		
	}
	@GetMapping("/get-moreinfo")// it is same session id what is @GetMapping("/get-info")
	public String getCourceMoreInfo(HttpServletRequest request) {
		return "its 4 months weekend cource "+request.getSession().getId();
		
	}
	@GetMapping("/csrf")
	public CsrfToken getCsrfTokesn(HttpServletRequest request) {
//it gives the csrf  token which the we can add manually it if we reach at csrf end point then we get
		// a header and we add that in postman and we delete, update  data but this way is wrong 
		// we have proffetionall way which we add delete request acces 
		
		return (CsrfToken) request.getAttribute("_csrf");
	}

}
