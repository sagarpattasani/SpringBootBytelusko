package in.sp.SpringDataJdbc.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.sp.SpringDataJdbc.model.Employee;

@Repository
public class EmployeeDao {
	@Autowired
	private JdbcTemplate jdbctemp;
	private String sql="INSERT INTO employee VALUES(?,?,?)";
	
	
	public void input(Employee emp) {
		jdbctemp.update(sql,emp.getId(),emp.getName(),emp.getCity());
		System.out.println("data inserted");
	}
	
	

}
