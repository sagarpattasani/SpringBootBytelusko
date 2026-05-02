package in.sp.main.service;


import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


import in.sp.main.entity.Vaccine;

public interface IVaccineService {

	public List<Vaccine> fetchByVaccineCompany(String companyName);

	public List<Vaccine> fetchByVaccineCompany(String comp1,String comp2);
	

List<String> fetchVaccinesByCost(Double startrange,Double maxRange);


public int updateThePriceByVaccineName(Double newPrice,String vacciename );

public int deleteTheVaccinesByVaccineNames(String vacciename );


public int insertVaccinesDetails(Integer id,String vacciename,String vaccineCompany,Double cost );

public LocalDateTime getTheSystemDateAndTime();


}