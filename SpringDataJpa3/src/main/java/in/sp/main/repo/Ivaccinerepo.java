package in.sp.main.repo;


import org.springframework.data.repository.PagingAndSortingRepository;

import in.sp.main.entity.Vaccine;

public interface Ivaccinerepo extends PagingAndSortingRepository<Vaccine,Integer> {

}
