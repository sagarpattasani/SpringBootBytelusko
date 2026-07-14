package com.sagar.SecurityProject1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sagar.SecurityProject1.entity.Users;
import com.sagar.SecurityProject1.service.UserService;

@Controller
public class TeluskoController{
	@Autowired
	private UserService service;
	
	
	BCryptPasswordEncoder bycrypt=new BCryptPasswordEncoder();
	
	
	@PostMapping("/add-user")
	public Users registerNewUser(@RequestBody Users user) {
		
		String encoded=bycrypt.encode(user.getPassword());
		user.setPassword(encoded);
		
		
		return service.Usersregister(user);
		
		
		
	}
	

	@GetMapping("/get-courceinfo")
	public String courceInfo() {
		return "telusko launched with devops"; 
		
		
		
	}
	

}
