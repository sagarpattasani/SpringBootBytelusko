package in.sp.SpringDataJdbc.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {
	@Autowired
	private JdbcTemplate jdbctemp;
	private String sql="INSERT INTO employee VALUES(1,'rohan','bengaluru')";
	public void input() {
		jdbctemp.update(sql);
		System.out.println("data inserted");
	}
	
	

}
