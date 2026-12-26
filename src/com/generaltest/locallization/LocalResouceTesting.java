package com.generaltest.locallization;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

public class LocalResouceTesting {

	public static void main(String[] args) {
		String language = "en";
		String country = "GB";
		String name = "cookies";
		BigDecimal price = BigDecimal.valueOf(9.89);
		int quentity = 4;
		LocalDate bestbefore = LocalDate.of(2012, Month.APRIL, 21);
		
		Locale l = new Locale(language,country);
		NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(l);
		NumberFormat numberFormat = NumberFormat.getNumberInstance(l);
		numberFormat.set
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMM yyyy",l);
		String fprice = currencyFormat.format(price);
		String fquantity = numberFormat.format(quentity);
		String flocalDate = dtf.format(bestbefore);
		
		ResourceBundle rb = ResourceBundle.getBundle("com.generaltest.locallization.message",l	);
		String wis = rb.getString("hello");
		String greed = MessageFormat.format(wis, "Mr. ");
		System.out.println(greed);
		String pattern = rb.getString("product");
		String result = MessageFormat.format(pattern, name,fprice,fquantity,flocalDate);
		System.out.println(result);
		
	}

}
