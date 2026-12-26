package com.generaltest.switchtest;

public class EnumSealedSwitchTest {
	// As of Java 21
	sealed interface Currency permits Coin {}
	enum Coin implements Currency { HEADS, TAILS } 

	static void goodEnumSwitch1(Currency c) {
	    switch (c) {
	        case Coin.HEADS -> {    // Qualified name of enum constant as a label
	            System.out.println("Heads");
	        }
	        case Coin.TAILS -> {
	            System.out.println("Tails");
	        }
	    }
	}

	static void goodEnumSwitch2(Coin c) {
	    switch (c) {
	        case HEADS -> {
	            System.out.println("Heads");
	        }
	        case Coin.TAILS -> {    // Unnecessary qualification but allowed
	            System.out.println("Tails");
	        }
	    }
	}
	//The following example is not allowed:

	// As of Java 21
	static void badEnumSwitch(Currency c) {
	    switch (c) {
	        case Coin.HEADS -> {
	            System.out.println("Heads");
	        }
	        case TAILS -> {         // Error - TAILS must be qualified
	            System.out.println("Tails");   
	        }
	        default -> {
	            System.out.println("Some currency");
	        }
	    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
