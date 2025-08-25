package com.nikhil.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.request.Passenger;
import com.nikhil.response.Ticket;

@RestController
public class TrainTicketRestController {
	Map<Integer, Ticket> tickets = new HashMap<>();
	
	@PostMapping(
			value = "/book-ticket",
			consumes = {"application/xml", "application/json"},
			produces = {"application/xml", "application/json"}
			)
	public Ticket bookTicket(@RequestBody Passenger passenger) {
		// logic to book ticket and save into db
		
		Random random = new Random();
		int ticketId = random.nextInt(1000, 9999);
		Ticket t = new Ticket();
		t.setTicketId(ticketId);
		t.setFrom(passenger.getFrom());
		t.setTo(passenger.getTo());
		t.setTicketStatus("Confirmed");
		t.setTrainNum(passenger.getTrainNum());
		t.setTktCost("1500 INR");
		
		tickets.put(ticketId, t);
		System.out.println(t);
		return t;
	}
	
	@GetMapping(
			value = "/get-ticket/{ticketId}",
			produces = {"application/xml", "application/json"}
			)
	public Ticket getTicket(@PathVariable Integer ticketId) {
		//logic to fetch ticket data from db by using id

		Ticket ticket = tickets.get(ticketId);
		System.out.println(ticket);
		if(tickets.containsKey(ticketId)) {
			return ticket;
		}
		return null;
	}
}
