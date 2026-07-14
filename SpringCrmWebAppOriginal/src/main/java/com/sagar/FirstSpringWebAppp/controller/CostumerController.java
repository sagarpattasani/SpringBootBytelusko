package com.sagar.FirstSpringWebAppp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sagar.FirstSpringWebAppp.model.Customer;
import com.sagar.FirstSpringWebAppp.service.IcostumerService;

@Controller
public class CostumerController {
	
	@Autowired
	private IcostumerService service;
	
	
	@GetMapping("/cxiInfo")
	public String getAllCxData(Model model) {
		
		 List<Customer> cxList =service.getcostumerInfo();
		 
		 model.addAttribute("customers" ,cxList);
		 
		 cxList.forEach(s-> System.out.println(s));
		
		return "costumerinfo";
	}
	
	
	
	@GetMapping("/showForm")

	public String getForm(Model model) {
		model.addAttribute("customer" , new Customer());
		
		return "showForm";
		
		
		
	}
	
	@PostMapping("/registerCostumer")
	public String registerCrx(@ModelAttribute("customer") Customer costumer,Model model) {
		service.RegisterCostumer(costumer);
		return "redirect:/cxiInfo";
		
		
	}
	
	@GetMapping("/updateForm")
	public String updateCx(@RequestParam("cxid") Integer id,Model model) {
		Customer cx= service.fetchCxById(id);
		model.addAttribute("customer",cx);
		return "updateForm";
	}
		
	
	@GetMapping("/deleteForm")
	public String deleteCx(@RequestParam("cxid") Integer id) {
		service.deleteCxRecord(id);
		
		return "redirect:/cxiInfo";
		
		
	}
	

	
}
