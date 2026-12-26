package com.generaltest.date;

import java.time.LocalDate;

public class DateTest {
	enum DateV{
		PARESENT,PAST,FUTURE;
	}

	public static void main(String[] args) {
		
		DateV v = DateV.PARESENT;
		LocalDate ld = LocalDate.now();
		switch(v) {
		case PARESENT:ld.equals(LocalDate.now());
		System.out.println("parsent Date "+LocalDate.now());
		break;
		case PAST:ld.isAfter(LocalDate.now());
		}

	}

}
