package in.sp.main.repo;

import org.springframework.data.repository.CrudRepository;

import in.sp.main.entity.Vaccine;

public interface Ivaccinerepo extends CrudRepository<Vaccine,Integer> {

}
