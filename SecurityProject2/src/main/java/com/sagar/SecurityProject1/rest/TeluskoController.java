package com.sagar.SecurityProject1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.SecurityProject1.entity.Users;
import com.sagar.SecurityProject1.service.UserService;

@RestController
public class TeluskoController{
	@Autowired
	private UserService service;
	
	
	BCryptPasswordEncoder bycrypt=new BCryptPasswordEncoder();
	
	
	@PostMapping("/add-user")
	public Users registerNewUser(@RequestBody Users user) {
		
		String encoded=bycrypt.encode(user.getPassword());
//if our passaword id safar123 then "safar123"  →  BCrypt  →  "$2a$12$xK9Lm3nP2qR5sT7uV8wX.yZ1aB3cD5eF7gH9iJ1kL3mN5oP7qR9s"
		user.setPassword(encoded);// set here as $2a$12$xK9Lm3nP2qR5sT7uV8wX.yZ1aB3cD5eF7gH9iJ1kL3mN5oP7qR9s
		
		
		return service.Usersregister(user);
		
		
		
	}
	

	@GetMapping("/get-courceinfo")
	public String courceInfo() {
		return "telusko launched with devops"; 
		
		
		
	}
	

}
