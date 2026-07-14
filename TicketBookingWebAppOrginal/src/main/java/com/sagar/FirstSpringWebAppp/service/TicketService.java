package com.sagar.FirstSpringWebAppp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sagar.FirstSpringWebAppp.entity.Passanger;
import com.sagar.FirstSpringWebAppp.repo.ITicketRepo;
@Service
public class TicketService implements IticketService {
	@Autowired
	private ITicketRepo repo;

	@Override
	public Passanger registerPassanger(Passanger passanger) {
		// TODO Auto-generated method stub
		return repo.save(passanger);
	}

	@Override
	public Passanger fetchPassangerInfo(Integer id) {
		// TODO Auto-generated method stub
		
		
		
		Optional<Passanger> optional =repo.findById(id);
		
		return  optional.get();
	}

}
