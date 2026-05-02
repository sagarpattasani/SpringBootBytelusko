package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/telusko2")  /// one application has more controller

public class SecondController {
	   @GetMapping("/welcome2")
	   public String displaySomeResponse2( Model model) {
		   System.out.println("model is implemented by"+model.getClass().getName());
			
			model.addAttribute("info" ,"we  are coming with aws cource ");
		
			return "home";
		}
}
