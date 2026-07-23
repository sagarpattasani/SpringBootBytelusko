package com.sagar.OAuthSecurityApp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SagarController {
	@GetMapping("/info")
	public String getCourceInfo() {
		return "Telusko has launched Devops with Aws";
	}

}
