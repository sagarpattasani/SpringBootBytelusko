package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class FirstController {
	
     @RequestMapping("welcome")
	public ModelAndView displaySomeResponse() {
		
		ModelAndView model = new ModelAndView();
		model.addObject("message","welcome to our first app");
		model.setViewName("index");
	
		return model;
	}
	
     @GetMapping("/welcome2")
  	public ModelAndView displaySomeResponse2() {
  		
  		ModelAndView model = new ModelAndView();
  		model.addObject("message","welcome to enjoy telusko learning");
  		model.setViewName("index");
  	
  		return model;
  	}

}
