package in.sp.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Vaccine;
import in.sp.main.repo.Ivaccinerepo;


@Service
public class vaccineserviceimpl implements IVaccineService {
	
	private Ivaccinerepo repo;
	
	
     @Autowired
	public void setRepo(Ivaccinerepo repo) {
		this.repo = repo;
	}

	 @Override
	 public Iterable<Vaccine> fetchDetailsBySorting(boolean status, String... properties) {
		// TODO Auto-generated method stub
	
	 Sort sort = Sort.by(status ? Direction.ASC : Direction.DESC, properties);
		 
		return repo.findAll(sort);
	 }


	 @Override
	 public List<Vaccine> fettchDetailsByPagination(int pgno, int pgsize, boolean status, String... properties) {

	Sort sort=Sort.by(status? Direction.ASC:Direction.DESC, properties);
	PageRequest pageble=PageRequest.of(pgno, pgsize, sort);
	Page<Vaccine> page = repo.findAll(pageble);
	return page.getContent();
	
	
	 }


	 @Override
	 public void fetchBypagination(int pagesize) {
		// TODO Auto-generated method stub
	
		 
		 Long  count=10l;
		 long pagecount=count/pagesize;
		 
		 
		 pagecount=count%pagesize==0? pagecount:pagecount++;
		 
		 for (int i=0;i<pagecount;i++) {
			 PageRequest pageble=PageRequest.of(i, pagesize);
			 Page< Vaccine> page= repo.findAll(pageble);
			 page.getContent().forEach(v-> System.out.println(v.getVacciename()+ ""+ v.getVaccineCompany() ));
			 
			 
			 System.out.println("*****************************************");
		
		 }
		
	 }


		
	
	}


