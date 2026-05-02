package com.sagar.FirstSpringWebAppp.service;

import java.util.List;

import com.sagar.FirstSpringWebAppp.model.Tourist;
import com.sagar.FirstSpringWebAppp.service.exception.TouristNotFoundException;

public interface ITouristService {
	
	
	String regissterTourist(Tourist tourist);
	Tourist fetchTouristById(Integer id ) throws TouristNotFoundException;
	List<Tourist> fetchAllTourListInfo();
	String upadteTheTouristInfo(Tourist tourist);
	String updateTouristBudget(Integer id ,Double budget);
	String deleteTouristInfoById(Integer id );

}
