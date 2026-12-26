package com.generaltest.date;

import java.time.LocalDateTime;

public class LocalDateTimeTest {

	public static void main(String[] args) {
		LocalDateTime today = LocalDateTime.now(); 
		System.out.println(today);
		LocalDateTime past = LocalDateTime.parse("2012-02-12T12:30");
		System.out.println(past);
		
	

	}

}
