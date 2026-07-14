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
		 
		 // String... properties means any number of string type data passed here

	
	 Sort sort = Sort.by(status ? Direction.ASC : Direction.DESC, properties);
	//if it is true tyhen it is Direction.ASc means asceeding order other wise descendeing order vaciines object
	 
		return repo.findAll(sort);
	 }


	 @Override
	 public List<Vaccine> fettchDetailsByPagination(int pgno, int pgsize, boolean status, String... properties) {

		 //pagination means in one page how many vaccine record i want 
		 //if i have mentioned in one page i want 3 records then it means in one page i want 3 vaccine objects show 
	Sort sort=Sort.by(status? Direction.ASC:Direction.DESC, properties);
	
	PageRequest pageble=PageRequest.of(pgno, pgsize, sort);
	// so i give here page number and page size means how many vaccine i want that page and it is stored in sort

	Page<Vaccine> page = repo.findAll(pageble);
	
	return page.getContent();//it gives return type list and  return the page withyn vaccine
	

	 }


	 @Override
	 public void fetchBypagination(int pagesize) {
	/* i do same thing what i do inside the fettchDetailsByPagination method but that
		 method is stacically print the vaccine if i want tp print other vaccine in another page 
		 then i want write the code for it dynamically so here i do dynamically all the vaccine 
		 i print all the vaccine dynamically
		 
		 */
		 
	
		 
		 Long  count=10l; // now i have 10 vaccine uin my database 
		 long pagecount=count/pagesize;
		 /* if i have 12 records then i wantb to store 3 vaccine in one page then 
		 tottal page is 12/3=4 means 4 page we show the vaccine 
		 */
		 
		 pagecount=count%pagesize==0? pagecount:pagecount++;
		 
		 
		 /* if it is a  ood number then means lets consider 14 vaccine is present then
		 
		 pagecount=14/5=2.8, so we write here if it is a odd number pagecount++ means 
				 here 2.8 becomes 3,  means it store vaccine objects 3 pages means in first page 5 and then 
				 2nd page 5 and third page 4
				 else as it is pagecount
				 
				 
				  */
				 
		 for (int i=0;i<pagecount;i++) {
			 PageRequest pageble=PageRequest.of(i, pagesize);
			 Page< Vaccine> page= repo.findAll(pageble);
			 page.getContent().forEach(v-> System.out.println(v.getVacciename()+ ""+ v.getVaccineCompany() ));
			 
			 
			 System.out.println("*****************************************");
		
		 }
		
	 }


		
	
	}


