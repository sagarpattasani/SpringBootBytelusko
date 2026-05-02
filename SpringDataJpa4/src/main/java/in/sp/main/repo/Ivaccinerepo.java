package in.sp.main.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Vaccine;

public interface Ivaccinerepo extends JpaRepository<Vaccine, Integer> {
	

}

