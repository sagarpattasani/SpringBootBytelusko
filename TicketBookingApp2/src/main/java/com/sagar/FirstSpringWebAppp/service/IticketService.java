package com.sagar.FirstSpringWebAppp.service;

import com.sagar.FirstSpringWebAppp.entity.Passanger;

public interface IticketService {
	Passanger registerPassanger(Passanger passanger );
	Passanger fetchPassangerInfo(Integer id );
	

}
