package in.sp.springBoot;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.springBoot.service.Amazon;



@SpringBootApplication
public class SpringBoot1Application {

	public static void main(String[] args) {
	
		
		
		ConfigurableApplicationContext container = SpringApplication.run(SpringBoot1Application.class, args);
	
	       Amazon amz = container.getBean(Amazon.class);
	
	int count=container.getBeanDefinitionCount();
	System.out.println("bean is "+count);
	Boolean status = amz.deliverProduct(4545.5);
	if(status) {
		System.out.println("product delivery sucessfully");
		
	}
	else {
		
		
		System.out.println(" product not delivery sucessfully");
	}
	}
	
	
	
	
	
	

}
