package in.sp.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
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
public Vaccine searchVaccineById(Integer id) {
	// TODO Auto-generated method stub
	return repo.getReferenceById(id);
}


@Override
public List<Vaccine> searchVaccineByGivenInfo(Vaccine vac) {
	// TODO Auto-generated method stub
	Example<Vaccine> exapmpe=Example.of(vac);
	
	return repo.findAll(exapmpe);
}


@Override
public String removeVaccineInfoByIds(Iterable<Integer> ids) {
	// TODO Auto-generated method stub
	
	
	
	
	
	List<Vaccine> list=repo.findAllById(ids);
	if(list.size() !=0)
		
	{
		repo.deleteAllByIdInBatch(ids);
		return "deleted for given id";
	}
	
	return "not deleted";
}




		
	
	}


