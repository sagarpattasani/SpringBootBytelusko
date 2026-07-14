package in.sp.main.service;

import java.util.List;

import in.sp.main.view.ResultView1;
import in.sp.main.view.view;

public interface IVaccineService {
	public <T extends view > List<T> fetchByCostLessThan(Double cost,Class<T> cls);
	
	/*	<T> any type of view child   means if i pass may be ResultView1,ResultView2,ResultView3
	
	 according to the whuich interface you want to call that much data you get of rows so it is called as dynamically 
	accoding to you how many rows acces create interface and that interface passing in 
	main method according to this you accees that mucg rows 
	*/
}