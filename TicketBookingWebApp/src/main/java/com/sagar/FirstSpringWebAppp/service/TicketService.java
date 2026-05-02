package com.sagar.FirstSpringWebAppp.service;

import org.springframework.boot.autoconfigure.web.reactive.function.client.WebClientAutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.sagar.FirstSpringWebAppp.entity.Passanger;
import com.sagar.FirstSpringWebAppp.entity.Ticket;

@Service
public class TicketService implements IticketService {
	
	
	String url="http://localhost:8484/TicketBookingAppApi/api/book-ticket/get-ticketnumber";
	String get_url="http://localhost:8484/TicketBookingAppApi/api/book-ticket//get-ticket/{ticketNumber}";

	@Override
	public Integer registerPassanger(Passanger passanger) {
	
		//Rest Template
		RestTemplate restTemplate=new RestTemplate();
		ResponseEntity<Integer> response=restTemplate.postForEntity(url, passanger, Integer.class);
	
		Integer ticketNmber = response.getBody();
		return ticketNmber ;
		
		
		
		//webTemplate
//		WebClient webClient = WebClient.create();
//	    Integer ticketNumber = webClient.post()
//	            .uri(url)
//	            .bodyValue(passanger)
//	            .retrieve()
//	            .bodyToMono(Integer.class)
//	            .block();
//
//	    return ticketNumber;
//	
	}

	@Override
	public Ticket getFullTicket(Integer ticketNumber) {

//		//Rest Template
		RestTemplate restTemplate=new RestTemplate();
		ResponseEntity<Ticket> response=restTemplate.getForEntity(get_url, Ticket.class, ticketNumber);
	
	
		Ticket ticket = response.getBody();
		return ticket ;
		
		//webTemplate
//		WebClient webClient = WebClient.create();
//	    Ticket ticket = webClient.get()
//	            .uri(get_url, ticketNumber)
//	            .retrieve()
//	            .bodyToMono(Ticket.class)
//	            .block();
//	    return ticket;
	}
	
	}




