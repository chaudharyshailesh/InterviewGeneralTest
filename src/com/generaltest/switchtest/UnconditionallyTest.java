package com.generaltest.switchtest;

public class UnconditionallyTest {
	static void matchAll(String s) {
	    switch(s) {
	        case String t:
	            System.out.println(t);
	            break;
	        default:
	            System.out.println("Something else");  // Error - dominated!
	    }
	}

	static void matchAll2(String s) {
	    switch(s) {
	        case Object o:
	            System.out.println("An Object");
	            break;
	        default:
	            System.out.println("Something else");  // Error - dominated!
	    }
	}

	// As of Java 21
	static int coverage(Object obj) {
	    return switch (obj) {           // Error - not exhaustive
	        case String s -> s.length();
	    };
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
