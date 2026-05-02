package com.sagar.FirstSpringWebAppp.service;

import com.sagar.FirstSpringWebAppp.entity.Passanger;
import com.sagar.FirstSpringWebAppp.entity.Ticket;

public interface IticketService {
	public Integer registerPassanger(Passanger passanger );
	public  Ticket getFullTicket(Integer ticketNumber );
	

}
