package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class FirstController {
	

   @GetMapping("/welcome")
   public String displaySomeResponse2(Model model) {
	   System.out.println("model implemented by "+model.getClass().getName());
	   model.addAttribute("info","we have first tract spring batch next weekend");
	   return "home";
	   
   }
	

}
