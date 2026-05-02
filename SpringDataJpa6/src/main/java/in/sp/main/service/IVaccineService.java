package in.sp.main.service;

import java.util.List;

import in.sp.main.view.ResultView1;
import in.sp.main.view.view;

public interface IVaccineService {
	public <T extends view > List<T> fetchByCostLessThan(Double cost,Class<T> cls);
}