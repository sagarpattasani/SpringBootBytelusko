package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
	public String registerVaccineInfo(Vaccine vaccine) {
		Vaccine vac= repo.save(vaccine);
		return "vacine info registerd " +vac.getId();
		
		
	}


	@Override
	public Iterable<Vaccine> registerMultipleVaccineInfo(Iterable<Vaccine> vaccines) {
		
	 return repo.saveAll(vaccines);
	}

	@Override
	public Long vaccinesCount() {
		return repo.count();
		
	
	}

	@Override
	public Boolean checkVaccineAvailability(Integer id) {
		return repo.existsById(id);
		
	}

	@Override
	public Iterable<Vaccine> getAllVaccinesInfo() {
		return repo.findAll();
	
	
	
	}

	@Override
	public Iterable<Vaccine> getAllVaccines(Iterable<Integer> ids) {
		return repo.findAllById(ids);
	}

	@Override
	public Optional<Vaccine> getVaccineById(Integer id) {
		return repo.findById(id);
		
		
	}

	@Override
	public String removeVaccineById(Integer id) {
		 Optional<Vaccine> optional = repo.findById(id);
		 if(optional.isPresent()) {
			 repo.deleteById(id);
			 return "record is deleted" + id+ "is deleted";
		 }
		 return "record is deleted" + id+ "is deleted due to it is not avilable ";

	}

	@Override
	public String removeVaccineByVaccine(Vaccine obj) {
	 Integer id = obj.getId();
	 Optional<Vaccine> optional = repo.findById(id);
	 if(optional.isPresent()) {
		 repo.deleteById(id);
		 return "record is deleted" + id+ "is deleted";
	 }
	 return "record is deleted" + id+ "is deleted due to it is not avilable ";

		
	}

	@Override
	public String removeAllVaccines(List<Integer> ids) {
		
		 List<Vaccine> vaccines = (List<Vaccine>) repo.findAllById(ids);
		int count1 = ids.size();
		int count2 = vaccines.size();
		if(count1==count2) {
			repo.deleteAllById(ids);
			return "vaccine  vaccine info deleletd";
			
		}
		return "failed to vaccine  info deleletd";
		
	
	}

}
