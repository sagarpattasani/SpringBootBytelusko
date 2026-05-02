package com.sagar.FirstSpringWebAppp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sagar.FirstSpringWebAppp.entity.Passanger;
import com.sagar.FirstSpringWebAppp.entity.Ticket;
import com.sagar.FirstSpringWebAppp.service.IticketService;

@Controller
public class TicketConTRoller {

    @Autowired
    private IticketService service;

    @GetMapping("/passanger-form")
    public String ticketForm(Model model) {
        model.addAttribute("passanger", new Passanger());
        return "index";
    }

    @PostMapping("/book-ticket")
    public String bookTicketForm(@ModelAttribute Passanger passanger, Model model) {
        Integer ticketNumber = service.registerPassanger(passanger);
        model.addAttribute("ticketNumber", ticketNumber);
        model.addAttribute("passanger", new Passanger());
        return "index";
    }

    @GetMapping("/ticket-form")
    public String getTicketForm(Model model) {
        model.addAttribute("passanger", new Passanger());
        return "ticket-form";
    }

    @GetMapping("/get-ticket")
    public String getTicket(@RequestParam("ticketNumber") Integer ticketNumber, Model model) {
        Ticket ticket = service.getFullTicket(ticketNumber);
        model.addAttribute("ticket", ticket);
        return "ticket-info";
    }
}