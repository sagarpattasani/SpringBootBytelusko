package com.sagar.FirstSpringWebAppp.controller;



import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class PathController {
	
	/*
	  
	  for single data access form user of the web ->
	  http://localhost:8484/TeluskoApp/getInfo/sagar 
	by type this you can get message from browser, hellosagar i hope you learning from this coerce  
	by this way receive data from client what enter  in the url but always we not  start question mark it is start with / 
	
,here  ex;-/sagar but it is compulsory  add the @PathVariable but it is not case of the queryController
	
	
	*/
	@GetMapping("/getInfo/{name}")
	public String getSomeInfo1(@PathVariable("name") String n,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this cource ";
		model.put("msg", info);
		return "home";
		
	}
	
	//
//	for multiple  receive data :->
//	http://localhost:8484/TeluskoApp/getInfo/name=sagar/cource=spring
	@GetMapping("/getInfo2/{name}/{cource}")
	public String getSomeInfo3(@PathVariable ("name") String n,@PathVariable("cource") String c,Map<String, Object> model) {
		
		String info="hello"+n + "  i hope you leanring from this"+c+" cource ";
		model.put("msg", info);
		return "home";
		
	}
	
	
	

}
