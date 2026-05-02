package in.sp.SpringJdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.sp.SpringJdbc.dao.Employeedaoimpl;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringJdbcApplication.class, args);
		Employeedaoimpl dao = container.getBean(Employeedaoimpl.class);
		dao.getEmployeeInfo().forEach(e-> System.out.println(e));
	}

}
