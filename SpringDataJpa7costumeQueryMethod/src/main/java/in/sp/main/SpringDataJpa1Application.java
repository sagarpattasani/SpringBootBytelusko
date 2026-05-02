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
       //service.fetchByVaccineCompany("crx").forEach(s-> System.out.println(s));
//service.fetchByVaccineCompany("who", "crx").forEach(s-> System.out.println(s));
//	
//service.fetchVaccinesByCost(4545.4,4545.4).forEach(s-> System.out.println(s));
//int  rowAffected=service.updateThePriceByVaccineName(454562.4, "tukuna");
//if(rowAffected !=0) 
//	{
//	System.out.println("sucess fully update");
//	}
//
//
//else {
//	System.out.println("not sucessfully update");
//}


//int  rowdeleted=service.deleteTheVaccinesByVaccineNames("tukuna");
//if(rowdeleted !=0) 
//	{
//	System.out.println("sucess fully delete");
//	}


//else {
//	System.out.println("not sucessfully delete");
//}
////
//int  rowInserted=service.insertVaccinesDetails(4, "alok", "who" ,4545.6);
//
//if(rowInserted !=0) 
//	{
//	System.out.println("sucess fully insert");
//	}
//
//
//else {
//	System.out.println("not sucessfully insert");
//}


System.out.println(service.getTheSystemDateAndTime());
	}
}