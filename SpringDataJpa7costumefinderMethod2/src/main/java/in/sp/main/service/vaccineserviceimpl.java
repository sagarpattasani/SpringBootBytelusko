package in.sp.main.service;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Vaccine;
import in.sp.main.repo.Ivaccinerepo;
import in.sp.main.view.ResultView1;
import in.sp.main.view.view;

@Service
public class vaccineserviceimpl implements IVaccineService {
	private Ivaccinerepo repo;
	@Autowired
	public void setRepo(Ivaccinerepo repo) {
		this.repo = repo;
}

@Override
public List<Vaccine> fetchByCost(Double cost) {
	// TODO Auto-generated method stub
	return repo.findByCost(cost);
}

@Override
public List<Vaccine> fetchByCostLessThanEqual(Double cost) {
	// TODO Auto-generated method stub
	return repo.findByCostLessThanEqual(cost);
}

@Override
public List<Vaccine> fetchByCostBetween(Double startCost, Double endingCost) {
	// TODO Auto-generated method stub
	return repo.findByCostBetween(startCost, endingCost);
}

@Override
public List<Vaccine> fetchByVaccineCompanyEquals(String name) {
	// TODO Auto-generated method stub
	return repo.findByVaccineCompanyEquals(name);
}

@Override
public List<Vaccine> fetchByVaccineNameInAndCostBetween(Collection<String> names, Double mincost, Double maxCost) {
	// TODO Auto-generated method stub
	return repo.findByVaccienameInAndCostBetween(names, mincost, maxCost);
}






		
	
	}


