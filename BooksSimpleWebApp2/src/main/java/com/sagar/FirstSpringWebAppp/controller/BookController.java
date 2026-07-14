fpackage com.sagar.FirstSpringWebAppp.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {
	
	@GetMapping("/home")
	public String getBooksIndfo() {
		
		return "home";
		
	
	}

	@GetMapping("/response")
	public String getBooksInfo(Map<String, Object> map) {
		String booksname[]=new String[] {"java " ,"springboot" ,"Hibernate"};
		
		
		for(String books:booksname) {
			System.out.println(books);
			
		}
		map.put("book", booksname);
		return "response";
		
		
		
	}

}