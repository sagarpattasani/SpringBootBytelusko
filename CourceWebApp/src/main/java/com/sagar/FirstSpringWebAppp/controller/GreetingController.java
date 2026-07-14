package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sagar.FirstSpringWebAppp.model.Cource;

@Controller
public class GreetingController {
	@GetMapping("/courceinfo")
public String  getTheCource(Model model) { //passing key value pair the data
	
	
	model.addAttribute("cid" ,"T1");
	model.addAttribute("cname" ,"sagar");

	model.addAttribute("cprice" ,"4545");
	return "cource";
	
}
	
	@GetMapping("/courceInfo2")
	public String getCourceDetails(Model model) {// passing the objects of Cource class data
		
		Cource cource= new Cource();
		cource.setCid(1);
		cource.setCname("devops");
		cource.setCprice(4515.3);
		model.addAttribute("cource" ,cource);
		return "courceInfo";
	}

}
