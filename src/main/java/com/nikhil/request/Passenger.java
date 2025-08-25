package com.nikhil.request;

import lombok.Data;

@Data
public class Passenger {
	private String fName;
	private String lName;
	private String from;
	private String to;
	private String doj;
	private String trainNum;
}
