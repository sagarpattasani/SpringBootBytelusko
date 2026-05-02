package com.sagar.main;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sagar.model.Alien;

public class main {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		ObjectMapper mapper= new ObjectMapper();
		
   
   
Alien alien =mapper.readValue(new  File("src/main/resources/json/sample.json"), Alien.class);

System.out.println(alien);
	}

}
