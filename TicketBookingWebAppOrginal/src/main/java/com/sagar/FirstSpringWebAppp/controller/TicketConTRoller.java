package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sagar.FirstSpringWebAppp.entity.Passanger;
import com.sagar.FirstSpringWebAppp.entity.Ticket;
import com.sagar.FirstSpringWebAppp.service.IticketService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/book-ticket")
@Tag(name = "TicketBookingAPI",description = "these are 2 apisonee will be recive passanger info and generete ticketnumber another will be genereate  full ticketinfo based on ticket number ")
public class TicketConTRoller {
	
	@Autowired
	private IticketService service;
	@PostMapping("/get-ticketnumber")
	@Operation(summary = "POST operation", description = "this Api will accept passanger info and Generate Ticket number ")
	public ResponseEntity<Integer> registerPassanger(@RequestBody Passanger passanger ){
		
		
		Passanger pass=service.registerPassanger(passanger);
		Integer ticketNumber=pass.getId();
		return new ResponseEntity<Integer>(ticketNumber,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/get-ticket/{ticketNumber}")
	@Operation(summary = "Get operation",description = "this will acceptTIcket Number and Generate FULl Ticket")
	public ResponseEntity<Ticket> getTicket(@PathVariable ("ticketNumber") Integer ticketNumber ){
		
		
		Passanger pasanger=service.fetchPassangerInfo(ticketNumber);
		Ticket ticket = new Ticket();
		ticket.setTicketNumber(pasanger.getId());
		ticket.setName(pasanger.getName());
		ticket.setDeparature(pasanger.getDeparture());
		ticket.setArrival(pasanger.getArival());
		ticket.setDateOfJourny(pasanger.getDateOfJourny());
		ticket.setStatus("conforimed");
		ticket.setTicketPrice(555.4);
		return new ResponseEntity<Ticket> (ticket,HttpStatus.OK);
		
		
		
	}

}
