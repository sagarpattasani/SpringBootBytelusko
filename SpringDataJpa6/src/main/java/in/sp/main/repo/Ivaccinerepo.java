package in.sp.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;
import in.sp.main.view.ResultView1;
import in.sp.main.view.view;

public interface Ivaccinerepo extends JpaRepository<Vaccine, Integer> {
	
public <T extends view > List<T> findByCostLessThan(Double cost,Class<T> cls);
}

