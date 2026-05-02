package in.sp.main;


import java.util.Collection;
import java.util.HashSet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.service.vaccineserviceimpl;




@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);

       vaccineserviceimpl service = container.getBean(vaccineserviceimpl.class);

//service.fetchByCost( 4545.4 ).forEach(s->System.out.println(s));
//service.fetchByCostLessThanEqual( 45.4 ).forEach(s->System.out.println(s));
//
//service.fetchByVaccineCompanyEquals( "codereapeerx" ).forEach(s->System.out.println(s));

//
//Collection<String> vaccinenames=new HashSet<>();
//vaccinenames.add("tukuna");
//vaccinenames.add("alok");
//service.fetchByVaccineNameInAndCostBetween( vaccinenames,4545.4,4545.4).forEach(s->System.out.println(s));
//
//	
	
	
	
	}
}