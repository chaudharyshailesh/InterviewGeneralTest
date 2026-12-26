package com.generaltest.switchtest;

public class SwitchesEnumTest {
	public enum Suit { CLUBS, DIAMONDS, HEARTS, SPADES }

	static void testforHearts(Suit s) {
	    switch (s) {
	        case HEARTS -> System.out.println("It's a heart!");
	        default -> System.out.println("Some other suit");
	    }
	}
	public static void main(String[] args) {
		Suit s= Suit.HEARTS;
		testforHearts(s);

	}

}
