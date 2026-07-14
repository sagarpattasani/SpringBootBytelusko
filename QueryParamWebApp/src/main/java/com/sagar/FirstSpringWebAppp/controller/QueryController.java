package com.sagar.FirstSpringWebAppp.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class QueryController {
	
	/*
	  
	  for single data acces form user of the web ->
	  http://localhost:8484/TeluskoApp/getInfo?name=sagar  
	by type this you can get message from browser, hellosagar i hope you learning from this coerce  
	by this way receive data from client what enter  in the url but always we start question mark ?name=sagar 
	

	
	
	*/
	@GetMapping("/getInfo1")
	public String getSomeInfo1(@RequestParam ("name") String n,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this cource ";
		model.put("msg", info);
		return "home";
		
	}/*
	 we can here aor any where i use the  @GetMapping({"/getInfo1","/sagar","/alok"}) means we call in the browser 
	http://localhost:8484/TeluskoApp/getInfo?name=sagar
	http://localhost:8484/TeluskoApp/sagar?name=sagar
	http://localhost:8484/TeluskoApp/alok?name=sagar
	 these three are same it is not for only the queryparam anywhere we use when we getmapping
	
	*/
	@GetMapping({"/getInfo5","/sagar","/alok"})
	
	public String Multiplewayview(@RequestParam ("name") String n,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this cource ";
		model.put("msg", info);
		return "home";
		
	}
	//	always it same to the what you give the parameter means if you give name then use type name in the url means ?name =sagar
	// neither we have other option we use @RequestParam which is use different
	
	
	@GetMapping("/getInfo")
	public String getSomeInfo(@RequestParam ("name") String n,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this cource ";
		model.put("msg", info);
		return "home";
		
	}
	
//
//	for multiple  receive data :->
//	http://localhost:8484/TeluskoApp/getInfo?name=sagar&cource=spring
	@GetMapping("/getInfo3")
	public String getSomeInfo3(@RequestParam ("name") String n,@RequestParam("cource") String c,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this"+c+" cource ";
		model.put("msg", info);
		return "home";
		
	}

}
