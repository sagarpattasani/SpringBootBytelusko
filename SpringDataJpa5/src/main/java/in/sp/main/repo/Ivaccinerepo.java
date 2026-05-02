package in.sp.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;
import in.sp.main.view.ResultView1;

public interface Ivaccinerepo extends JpaRepository<Vaccine, Integer> {
	
List<ResultView1> findByCostLessThan(Double cost);
}

