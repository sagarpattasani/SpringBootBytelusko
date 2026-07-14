package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.main.entity.Employee;
import in.sp.main.repo.Employeerepo;

@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);
//		
//		
//		Employeerepo bean = container.getBean(Employeerepo.class);
//		bean.save(new Employee( 1,"kunal" ,"nateri"));
//		
//		System.out.println(bean.getClass().getName());
//		
}

}
