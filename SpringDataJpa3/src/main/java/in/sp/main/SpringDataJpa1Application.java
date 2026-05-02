package in.sp.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.entity.Vaccine;
import in.sp.main.service.IVaccineService;
import in.sp.main.service.vaccineserviceimpl;

@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);
		
	 vaccineserviceimpl service = container.getBean(vaccineserviceimpl.class);
	 service.fetchDetailsBySorting(true, "vacciename","vaccineCompany")	
	 .forEach(v-> System.out.println(v.getVacciename()+ ""+ v.getVaccineCompany() ));
	 
//	 
//	 service.fettchDetailsByPagination(1,2,true, "vacciename","vaccineCompany")	
//	 .forEach(v-> System.out.println(v.getVacciename()+ ""+ v.getVaccineCompany()));
//	 
	 

	 
	// service.fetchBypagination(3);
	 
	 
	}

}
