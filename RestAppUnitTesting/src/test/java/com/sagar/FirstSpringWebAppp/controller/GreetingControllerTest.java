package com.sagar.FirstSpringWebAppp.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.sagar.FirstSpringWebAppp.model.Student;
import com.sagar.FirstSpringWebAppp.service.IGreetings;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(GreetingController.class)
public class GreetingControllerTest {
	
	/*
 when(...).thenReturn(...)  -> Define what the mock should return.
 verify(...)                -> Check whether the mock method was called.
 any()                      -> Accept any argument.
 eq()                       -> Match an exact argument.
 thenThrow(...)             -> Simulate an exception.
 times(n)                   -> Verify exact number of calls.
 never()                    -> Verify method was never called.
 atLeastOnce()              -> Verify method was called at least once
 
 
	 */
	
	
@MockitoBean
//@MockitoBean is used in Spring Boot tests to create a Mockito mock object and place it 
//into the Spring Application Context
	private IGreetings service;
	
	
	@Autowired
	private MockMvc mockmvc;
	
	
	//mocking
	@Test
	@Disabled
	void testGetWishes() throws Exception {
		
	Mockito.when(service.generateWish("sagar")).thenReturn("good morning");
	
	
	//ReqestObject
	MockHttpServletRequestBuilder requestBuilder= MockMvcRequestBuilders.get("/greet");
	
	     ResultActions result = mockmvc.perform(requestBuilder);
	     
	    MvcResult mvcResult = result.andReturn();
	   MockHttpServletResponse response = mvcResult.getResponse();
	  int statuscode = response.getStatus();
	  
	
	//Assertion
	  
	  assertEquals(200, statuscode);
	
}
	
	
	
	@Test
	void testAddStudent() throws Exception {

		//mocking
		Mockito.when(service.addStudent(ArgumentMatchers.any())).thenReturn(true);
		
		
		Student student=new Student(1,"sagar","bbsr");
	ObjectMapper objectMapper = new ObjectMapper();
	String json=objectMapper.writeValueAsString(student);
	
	
	//RequestBuilder
	
	MockHttpServletRequestBuilder requestBuilder=MockMvcRequestBuilders.post("/add")
			.contentType(MediaType.APPLICATION_JSON)
			.content(json);
	ResultActions result=mockmvc.perform(requestBuilder);
	MvcResult mvcResult = result.andReturn();
	
MockHttpServletResponse response = mvcResult.getResponse();
int statuscode=response.getStatus();


//assertions

assertEquals(200, statuscode);

	
	
	
		
		
		
	}
}
