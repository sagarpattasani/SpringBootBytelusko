package in.sp.main;

import in.sp.main.entity.Vaccine;
import in.sp.main.service.vaccineserviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);

       vaccineserviceimpl service = container.getBean(vaccineserviceimpl.class);
//       Vaccine vac=service.searchVaccineById(105);
//       System.out.println(vac);
//       
       
//Vaccine vac = new Vaccine("kunal" ,"crx",4545.4);
//vac.setId(153);
//service.searchVaccineByGivenInfo(vac).forEach(v-> System.out.println(v));
	 
//	
       
       
       
       
       
//       
//     List<Integer> id= new ArrayList<>();
//     id.add(3);
//     id.add(52);
//     id.add(53);
//     String statuus=service.removeVaccineInfoByIds(id);
//     System.out.println(statuus);
//	
//	
	



	
	}	

}
