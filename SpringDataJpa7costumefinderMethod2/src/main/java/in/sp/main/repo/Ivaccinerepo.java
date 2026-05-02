package in.sp.main.repo;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;

public interface Ivaccinerepo extends JpaRepository <Vaccine, Integer> {
public List<Vaccine> findByCost(Double cost);
public List<Vaccine> findByCostLessThanEqual(Double cost );
public List<Vaccine> findByCostBetween(Double startCost , Double endingCost);

public List<Vaccine> findByVaccineCompanyEquals(String name );

List<Vaccine> findByVaccienameInAndCostBetween(Collection<String> names, Double startCost, Double endCost);


}

