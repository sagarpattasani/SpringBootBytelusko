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
//	 String status= service.registerVaccineInfo(new Vaccine("sagar" ,"sp",45.4));
//	 System.out.println(status);
//	 
//	 
	 List<Vaccine>  vacccines= new ArrayList<Vaccine>();
	 vacccines.add(new Vaccine("alok" ,"who" ,4545.4) );
	 vacccines.add(new Vaccine("kunal" ,"crx" ,4545.4) );
	 vacccines.add(new Vaccine("tukuna" ,"codereapeerx" ,4545.4) );
	 
	 vacccines.add(new Vaccine("opp" ,"njdj" ,4545.4) );
	 vacccines.add(new Vaccine("opjnnk" ,"dfjfn" ,4545.4) );
	 vacccines.add(new Vaccine("obnymbuu" ,"nfgf" ,4545.4) );
	 
	service.registerMultipleVaccineInfo(vacccines).forEach(v->System.out.println(v));;
//	
//	 
//	 
//	Long count = service.vaccinesCount();
//	System.out.println(" number of vaccine "+ count);
//	int id=2;
//	Boolean status = service.checkVaccineAvailability(id);
//	if(status) System.out.println("vaccine avilabe "+id );
//	else
//		 System.out.println("vaccine not avilabe "+id );
//	
//	
//	 service.getAllVaccinesInfo().forEach(v->System.out.println(v));
//	
//	
//	List<Integer> ids= new ArrayList<>();
//	ids.add(2);
//	ids.add(4);
//	service.getAllVaccines(ids).forEach(v->System.out.println(v));
	 
//	 Integer id=1;
//	 Optional< Vaccine> optinal=service.getVaccineById(id);
//	 if(optinal.isPresent()) {
//		 System.out.println(optinal.get());
//		 
//	 }
//	 else {
//		 System.out.println("vaccine " +id + "not present  ");
//	 }

//	 
//	 Vaccine vac1= new Vaccine("polio" ,"who" ,45.4);
//	 vac1.setId(2);
//	 String staus=service.removeVaccineByVaccine(vac1);
//	 System.out.println(staus);
//	 
	 
//	 
//	 	List<Integer> ids= new ArrayList<>();
//		ids.add(2);
//		ids.add(4);
//		ids.add(1);
//		String status = service.removeAllVaccines(ids);
//		System.out.println(status);
	 
	 
	 
	 
	 
	}

}
