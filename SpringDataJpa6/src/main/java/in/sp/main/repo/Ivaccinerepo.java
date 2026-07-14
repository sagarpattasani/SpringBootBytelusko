package in.sp.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;
import in.sp.main.view.ResultView1;
import in.sp.main.view.view;

public interface Ivaccinerepo extends JpaRepository<Vaccine, Integer> {
	
/*
  we havee dynamically means if 
	i some time need 2 or may be 5 or may br 3 rows of my data base then we use the dynamic projection

 */
	
	//findBy-propetyName-keyWord
	
public <T extends view > List<T> findByCostLessThan(Double cost,Class<T> cls);//<T> any type of data
}

