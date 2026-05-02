package in.sp.SpringJdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import in.sp.SpringJdbc.model.Employee;
@Repository("dao")
public class Employeedaoimpl implements Employeedao {
	@Autowired
	private DataSource datasource;
	private String sql_Query="SELECT * FROM employee";
	List<Employee> employees=null;
	
	

	@Override
	public List<Employee> getEmployeeInfo() {
		try {
			
			Connection connection= datasource.getConnection();
			PreparedStatement prsmnt=connection.prepareStatement(sql_Query);
		ResultSet rs = prsmnt.executeQuery();
		employees= new ArrayList<>();
		while(rs.next()) {
			
			Employee emp= new Employee();
			emp.setId(rs.getInt(1));
			emp.setName(rs.getString(2));
			emp.setCity(rs.getString(3));
			employees.add(emp);
		}}
		catch(Exception e) {
			e.printStackTrace();
		}
		
			
		return employees;
		}

}
