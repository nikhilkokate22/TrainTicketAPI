package com.nikhil.response;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@XmlRootElement
@Data
public class Ticket {
	private Integer ticketId;
	private String from;
	private String to;
	private String trainNum;
	private String ticketStatus;
	private String tktCost;
}
