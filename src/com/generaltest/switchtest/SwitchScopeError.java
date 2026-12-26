package com.generaltest.switchtest;

public class SwitchScopeError {

	// As of Java 21
	static void testScope3(Object obj) {
	    switch (obj) {
	        case Character c:
	            if (c.charValue() == 7) {
	                System.out.print("Ding ");
	            }
	            if (c.charValue() == 9) {
	                System.out.print("Tab ");
	            }
	            System.out.println("Character");
	        default:
	            System.out.println();
	    }
	}

	// As of Java 21
	static void testScopeError(Object obj) {
	    switch (obj) {
	        case Character c:
	            if (c.charValue() == 7) {
	                System.out.print("Ding ");
	            }
	            if (c.charValue() == 9) {
	                System.out.print("Tab ");
	            }
	            System.out.println("character");
	            
	        case Integer i:                 // Compile-time error
	            System.out.println("An integer " + i);
	        default:
	            break;
	    }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
