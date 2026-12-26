package com.generaltest.switchtest;

public class SwitchNullTest {
	// As of Java 21
	static void testFooBarNew(String s) {
	    switch (s) {
	        case null         -> System.out.println("Oops");
	        case "Foo", "Bar" -> System.out.println("Great");
	        default           -> System.out.println("Ok");
	    }
	}
	// As of Java 21
	static void testStringNew(String response) {
	    switch (response) {
	        case null -> {System.out.println("null"); }
	        case String s
	        when s.equalsIgnoreCase("YES") -> {
	            System.out.println("You got it");
	        }
	        case String s
	        when s.equalsIgnoreCase("NO") -> {
	            System.out.println("Shame");
	        }
	        case String s -> {
	            System.out.println("Sorry?");
	        }
	    }
	}
	// As of Java 21
	static void testStringEnhanced(String response) {
	    switch (response) {
	        case null -> { }
	        case "y", "Y" -> {
	            System.out.println("You got it");
	        }
	        case "n", "N" -> {
	            System.out.println("Shame");
	        }
	        case String s
	        when s.equalsIgnoreCase("YES") -> {
	            System.out.println("You got it");
	        }
	        case String s
	        when s.equalsIgnoreCase("NO") -> {
	            System.out.println("Shame");
	        }
	        case String s -> {
	            System.out.println("Sorry?");
	        }
	    }
	}
	public static void main(String[] args) {
		String s ="Foo";
		testStringNew(null);

	}

}
