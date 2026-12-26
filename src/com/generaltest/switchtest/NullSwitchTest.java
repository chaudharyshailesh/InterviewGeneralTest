package com.generaltest.switchtest;

public class NullSwitchTest {

	static void nullMatch1(Object obj) {
	    switch (obj) {
	        case CharSequence s  -> System.out.println("String: " + s);
	        case Integer i -> System.out.println("Integer");
	        default        -> System.out.println("default");
	    }
	}
	// As of Java 21
	static void nullMatch2(Object obj) {
	    switch (obj) {
	        case String s  -> System.out.println("String: " + s);
	        case Integer i -> System.out.println("Integer");
	        default        -> System.out.println("default");
	    }
	}

	// As of Java 21
	static void nullMatch3(Object obj) {
	    switch (obj) {
	        case null      -> throw new NullPointerException();
	        case String s  -> System.out.println("String: " + s);
	        case Integer i -> System.out.println("Integer");
	        default        -> System.out.println("default");
	    }
	}
	public static void main(String[] args) {
		nullMatch3(null);

	}

}
