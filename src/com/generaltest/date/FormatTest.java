package com.generaltest.date;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class FormatTest {

	public static void main(String[] args) {
		var fmt = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT).withLocale(Locale.CHINESE);
		
		System.out.println(fmt.format("14.00"));
	}

}

