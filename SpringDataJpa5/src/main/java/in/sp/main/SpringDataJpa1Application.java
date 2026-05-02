package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.service.vaccineserviceimpl;

@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);

       vaccineserviceimpl service = container.getBean(vaccineserviceimpl.class);



	service.fetchByCost(565656.4)
	.forEach(v-> System.out.println(v.getVacciename()+ " " +v.getVaccineCompany()));
	}	

}
