package com.sagar.FirstSpringWebAppp.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;


@Controller
@RequestMapping("/telusko")
public class FirstController {
	
	/*
	
   @RequestMapping(value="/welcome", method=RequestMethod.GET)
   // old way use get value but now use @GetMapping expect method=RequestMethod.GET 
	public ModelAndView displaySomeResponse() {
		
		ModelAndView model = new ModelAndView();
		model.addObject("message","hello welcome to our first app");
		model.setViewName("home");
	
		return model;
	}
	
	*/

	
	
	
	/*
	
new version use the getmapping
   @GetMapping("/welcome")
   public ModelAndView displaySomeResponse() {
    // old way use get value but now use @GetMapping expect method=RequestMethod.GET 
		
		ModelAndView model = new ModelAndView();
		model.addObject("message","Hello enjoy the apps ");
		model.setViewName("home");
	
		return model;
	}
 
	*/
   
   @GetMapping("/welcome")

   public String displaySomeResponse2( Model model) {
	   System.out.println("model is implemented by"+model.getClass().getName());
		
		model.addAttribute("info" ,"we have fast tract spring boot batch ");
	
		return "home";
	}
   @GetMapping("/skill")

   public String displaySomeResponse3( Model model) {   
	   System.out.println("model is implemented by"+model.getClass().getName());
		
		model.addAttribute("focus" ,"focous is very important skill ");
	
		return "focus";
	}
   
   
   @GetMapping("/info")// we are  implement this by beacause model by default use the map key value pair 

   public String displaySomeResponse4( Map<String , Object> map) {
	   
	   System.out.println(map.getClass().getName());//the same class use in model implemented that implemented in map but we use always model 
	  map.put("info", "devops with aws ");
	  

	
		return "telusko";
	}
	
   
   @GetMapping("/telusko")  //if fronted jsp file name is equal to the end point then the return type void 

   public void displaySomeResponse5( Map<String , Object> map) {
	  map.put("info", "devops with aws  will start frpm today");

	return;
	}
	

}
