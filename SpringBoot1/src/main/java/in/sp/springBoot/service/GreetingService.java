package in.sp.springBoot.service;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GreetingService implements Igretting{
	@Autowired
	private LocalTime localtime;
	

	@Override
	public String generateWish(String name) {

		
		int hour= localtime.getHour();
		
		if(hour<12)
			return "good morning "+ name;
				
		else if(hour<16)
			return "good Afternoon "+ name;
		else if(hour<20)
			return "good Evening "+ name;
		else 
			return "good Night "+ name;
	
	}


}
