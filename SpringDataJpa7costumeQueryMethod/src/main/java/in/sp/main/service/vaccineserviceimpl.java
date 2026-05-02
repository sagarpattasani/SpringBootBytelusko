package in.sp.main.service;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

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
	public List<Vaccine> fetchByVaccineCompany(String companyName) {
		return repo.searchByVaccineCompany(companyName);
	}
	@Override
	public List<Vaccine> fetchByVaccineCompany(String comp1, String comp2) {
		return repo.searchByVaccineCompany(comp1,comp2);
	}
	@Override
	public List<String> fetchVaccinesByCost(Double startrange, Double maxRange) {
	return repo.searchVaccinesByCost(startrange, maxRange);
	}
	@Override
	public int updateThePriceByVaccineName(Double newPrice, String vacciename) {
	return repo.updatePriceByVaccineName(newPrice, vacciename);
	}
	@Override
	public int deleteTheVaccinesByVaccineNames(String vacciename) {
	return repo.deleteVaccinesByVaccineNames(vacciename);
	}
	@Override
	public int insertVaccinesDetails(Integer id, String vacciename, String vaccineCompany, Double cost) {
	return repo.insertVaccinesInfo(id, vacciename, vaccineCompany, cost);
	}
	@Override
	public LocalDateTime getTheSystemDateAndTime() {
	return repo.getTheSystemDateAndTime();
	}	}


