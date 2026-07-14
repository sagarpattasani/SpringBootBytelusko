package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FirstController {
	
     @RequestMapping("welcome")// older approch 
	public ModelAndView displaySomeResponse() {
		
		ModelAndView model = new ModelAndView();
		model.addObject("message","welcome to our first app");
		model.setViewName("index");
	
		return model;
	}

}
