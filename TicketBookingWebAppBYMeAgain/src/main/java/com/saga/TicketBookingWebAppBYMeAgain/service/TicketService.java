package com.saga.TicketBookingWebAppBYMeAgain.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.saga.TicketBookingWebAppBYMeAgain.model.Passenger;
import com.saga.TicketBookingWebAppBYMeAgain.model.Ticket;




@Service
public class TicketService  implements ITicketService {
	
		
		
		String url="http://localhost:8484/TicketBookingAppApi/api/book-ticket/get-ticketnumber";
		String get_url="http://localhost:8484/TicketBookingAppApi/api/book-ticket//get-ticket/{ticketNumber}";

		@Override
		public Integer registerPassanger(Passenger passanger) {
		
			//Rest Template
			RestTemplate restTemplate=new RestTemplate();
			ResponseEntity<Integer> response=restTemplate.postForEntity(url, passanger, Integer.class);
		
			Integer ticketNmber = response.getBody();
			return ticketNmber ;
			
			
			
			//webTemplate
//			WebClient webClient = WebClient.create();
//		    Integer ticketNumber = webClient.post()
//		            .uri(url)
//		            .bodyValue(passanger)
//		            .retrieve()
//		            .bodyToMono(Integer.class)
//		            .block();
	//
//		    return ticketNumber;
	//	
		}

		@Override
		public Ticket getFullTicket(Integer ticketNumber) {

//			//Rest Template
			RestTemplate restTemplate=new RestTemplate();
			ResponseEntity<Ticket> response=restTemplate.getForEntity(get_url, Ticket.class, ticketNumber);
		
		
			Ticket ticket = response.getBody();
			return ticket ;
			
			//webTemplate
//			WebClient webClient = WebClient.create();
//		    Ticket ticket = webClient.get()
//		            .uri(get_url, ticketNumber)
//		            .retrieve()
//		            .bodyToMono(Ticket.class)
//		            .block();
//		    return ticket;
		}
		
		}


