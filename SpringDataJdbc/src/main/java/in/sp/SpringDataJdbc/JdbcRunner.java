package in.sp.SpringDataJdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.sp.SpringDataJdbc.dao.EmployeeDao;
import in.sp.SpringDataJdbc.model.Employee;
@Component
public class JdbcRunner implements CommandLineRunner {
	@Autowired
private EmployeeDao dao;

	@Override
	public void run(String... args) throws Exception {
	dao.input(new Employee(2,"rohit","cuttack"));
	}

}
