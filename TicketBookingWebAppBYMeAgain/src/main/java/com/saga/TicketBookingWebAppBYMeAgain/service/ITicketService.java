package com.saga.TicketBookingWebAppBYMeAgain.service;

import com.saga.TicketBookingWebAppBYMeAgain.model.Passenger;
import com.saga.TicketBookingWebAppBYMeAgain.model.Ticket;

public interface ITicketService {


	
		public Integer registerPassanger(Passenger passanger );
		public  Ticket getFullTicket(Integer ticketNumber );
		

	}


