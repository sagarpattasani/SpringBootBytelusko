package in.sp.main.service;

import java.util.Collection;
import java.util.List;

import in.sp.main.entity.Vaccine;

public interface IVaccineService {
	public List<Vaccine> fetchByCost(Double cost);
	public List<Vaccine> fetchByCostLessThanEqual(Double cost );
	public List<Vaccine> fetchByCostBetween(Double startCost , Double endingCost);

	public List<Vaccine> fetchByVaccineCompanyEquals(String name );
	public List<Vaccine> fetchByVaccineNameInAndCostBetween(Collection<String> names,Double mincost,Double maxCost);

}