package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.model.Student;

@RestController
@RequestMapping("api2")
public class StudentController {
	
	

	@GetMapping("/info")
	
	public ResponseEntity<Student>  studentInfo1(){
	Student st = new Student(1,"sagar","cuttack");
		return new ResponseEntity<Student>(st,HttpStatus.OK);

		
	}

	@GetMapping("/info2")
	
	public Student studentInfo2(){
		
		
	Student st = new Student(1,"alok","bbsr");
		return st;
	

}
	
	
	@PostMapping("/add")
	
	public String addStudent(@RequestBody Student data){
		
		System.out.println(data);
		return "data saved";
	

}
}