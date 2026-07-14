package in.sp.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;
import in.sp.main.view.ResultView1;

public interface Ivaccinerepo extends JpaRepository<Vaccine, Integer> {
	
	/*static projection 
	 means if i want search or print or acces  specfic columns  from my database 
	  then i use static projection
	 */
	//findBY_propertyname-keyword  by this formula we create the methods 
List<ResultView1> findByCostLessThan(Double cost);

/*
  here we create findBy,property name =Cost whichi is my entityclass here i want to find data lessthan 

some cost all the keyword avialabe in the website lessthan is a keyword 
 */
}

