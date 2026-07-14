package com.sagar.FirstSpringWebAppp.service;

import com.sagar.FirstSpringWebAppp.model.Student;

public interface IGreetings {

	
	String generateWish( String name);
	Boolean addStudent(Student st);
}
