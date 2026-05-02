package in.sp.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.repo.Ivaccinerepo;
import in.sp.main.view.ResultView1;

@Service
public class vaccineserviceimpl implements IVaccineService {
	
	private Ivaccinerepo repo;
	
@Autowired
	public void setRepo(Ivaccinerepo repo) {
		this.repo = repo;
	}

@Override
public List<ResultView1> fetchByCost(Double cost) {
	// TODO Auto-generated method stub
	return repo.findByCostLessThan(cost);
}





		
	
	}


