package com.sagar.FirstSpringWebAppp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sagar.FirstSpringWebAppp.service.IGreetings;

import jakarta.servlet.http.HttpServletResponse;
@Controller
public class GreetingController {
	
	
	
	@Autowired
	private IGreetings greetService;
	
	
	@GetMapping("/greet")
	 public String generateWish(Model model) {
		 
		 
		 
		 String greetings=greetService.generateWish("sagar");
		 model.addAttribute("Wish",greetings);
		 return "greeting";
	 }
	
	
	@GetMapping("/wish")// we do like spring web mvc like servlet
	 public void generateWish2(HttpServletResponse response ) throws IOException {
		 
		 
		 
		 String greetings=greetService.generateWish("sagar");//this methods use also in the servlet 
		 
		 PrintWriter writer =response.getWriter();
		 writer.println("<h1>  hello this msg from controller" + greetings +"</h1>");
	 }
	

}
