package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.service.vaccineserviceimpl;
import in.sp.main.view.ResultView2;

@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);

       vaccineserviceimpl service = container.getBean(vaccineserviceimpl.class);

service.fetchByCostLessThan(56566.5, ResultView2.class).forEach(s-> System.out.println(s.getVacciename()+"   " +s.getVaccineCompany()+"   "+s.getCost()));

}
}