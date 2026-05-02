package in.sp.springBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.springBoot.service.Sagar;

@SpringBootApplication
public class SpringBoot1Application {

	public static void main(String[] args) {
	
		
		
		ConfigurableApplicationContext container = SpringApplication.run(SpringBoot1Application.class, args);
	
	Sagar sagar = container.getBean(Sagar.class);
	
	
//	sagar.init();
//	sagar.init2();
//	
	
	
	}
	
	
	
	
	
	

}
