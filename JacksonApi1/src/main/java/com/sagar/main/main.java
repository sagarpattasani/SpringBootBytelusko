package com.sagar.main;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sagar.model.Alien;

public class main {

	public static void main(String[] args) throws JsonProcessingException {
		// TODO Auto-generated method stub
		
		Alien alien = new Alien(1,"sagar","bbsr");
		System.out.println("java objects "+alien);//java objects Alien [id=1, name=sagar, city=bbsr]
		
		
		ObjectMapper mapper= new ObjectMapper();
		String json = mapper.writeValueAsString(alien);
		System.out.println("json data" +json);//json data{"id":1,"name":"sagar","city":"bbsr"}
		
   Object json2 = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(alien);
   System.out.println(" properly json data"+json2);
   
   
   /*     
    
    properly json data{
  "id" : 1,
  "name" : "sagar",
  "city" : "bbsr"
}

 
 */

	}

}
