package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.dto.CostumerDto;
import in.sp.main.service.IcostumerService;
import in.sp.main.service.IcostumerServiceImpl;
import in.sp.main.utils.IdGenerator;

@SpringBootApplication
public class SpringDataMongodb123Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataMongodb123Application.class, args);
//	
//	IcostumerService service=container.getBean(IcostumerServiceImpl.class);
//	CostumerDto dto= new CostumerDto(1,"Rohan","Bengaluru");
//	String status=service.registerCustomer(dto);
//	System.out.println(status);
//	service.findAllCustomers().forEach(s->System.out.println(s));
	
	
//	
//		
//		IcostumerService service=container.getBean(IcostumerServiceImpl.class);
//		CostumerDto dto= new CostumerDto();
//		dto.setCity("pune");
//		dto.setCustNo(6);
//		dto.setId(IdGenerator.generateId());
//		dto.setName("sagar");
//		String status=service.registerCustomer(dto);
//		System.out.println(status);
//		service.findAllCustomers().forEach(s->System.out.println(s));
		

		
		IcostumerService service=container.getBean(IcostumerServiceImpl.class);
		CostumerDto dto= new CostumerDto();
		dto.setCity("Ahemadbad");
		dto.setCustNo(8);
		dto.setId(IdGenerator.generateId());
		dto.setName("kunal");
		String status=service.registerCustomer(dto);
		System.out.println(status);
		service.findAllCustomers().forEach(s->System.out.println(s));
		
		
//		String status=service.removeDocument("0a1d4148-4c21-40e2-b199-f516f6de91c6");
//		System.out.println(status);
//		service.findAllCustomers().forEach(s->System.out.println(s));
	}

}
