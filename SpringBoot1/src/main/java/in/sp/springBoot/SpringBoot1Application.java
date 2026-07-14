package in.sp.springBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.springBoot.service.GreetingService;
import in.sp.springBoot.service.Igretting;

@SpringBootApplication
public class SpringBoot1Application {

	public static void main(String[] args) {
	ConfigurableApplicationContext container = SpringApplication.run(SpringBoot1Application.class, args);
	GreetingService greet = container.getBean(GreetingService.class);
	String status=greet.generateWish("sagar");
	System.out.println(status);
	
	
//	
//	  Igretting greet = container.getBean(Igretting.class);
//	String status=greet.generateWish("sagar");  // it is also work beacuse the GreetingService implements Igretting
//	System.out.println(status);
//	
//		
		
		
		
	

	}
}
