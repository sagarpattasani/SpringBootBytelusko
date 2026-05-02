package in.sp.main.repo;

import org.springframework.data.repository.CrudRepository;

import in.sp.main.entity.Employee;

public interface Employeerepo extends CrudRepository<Employee, Integer>  {

}
