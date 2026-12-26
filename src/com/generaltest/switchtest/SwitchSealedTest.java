package com.generaltest.switchtest;

public class SwitchSealedTest {
	sealed interface CardClassification permits Suit, Tarot {}
	public enum Suit implements CardClassification { CLUBS, DIAMONDS, HEARTS, SPADES }
	final class Tarot implements CardClassification {}

	static void exhaustiveSwitchWithoutEnumSupport(CardClassification c) {
	    switch (c) {
	        case Suit s when s == Suit.CLUBS -> {
	            System.out.println("It's clubs");
	        }
	        case Suit s when s == Suit.DIAMONDS -> {
	            System.out.println("It's diamonds");
	        }
	        case Suit s when s == Suit.HEARTS -> {
	            System.out.println("It's hearts");
	        }
	        case Suit s -> {
	            System.out.println("It's spades");
	        }
	        case Tarot t -> {
	            System.out.println("It's a tarot");
	        }
	    }
	}
	// As of Java 21
	static void exhaustiveSwitchWithBetterEnumSupport(CardClassification c) {
	    switch (c) {
	        case Suit.CLUBS -> {
	            System.out.println("It's clubs");
	        }
	        case Suit.DIAMONDS -> {
	            System.out.println("It's diamonds");
	        }
	        case Suit.HEARTS -> {
	            System.out.println("It's hearts");
	        }
	        case Suit.SPADES -> {
	            System.out.println("It's spades");
	        }
	        case Tarot t -> {
	            System.out.println("It's a tarot");
	        }
	    }
	}
	public static void main(String[] args) {
		SwitchSealedTest t = new SwitchSealedTest();
		CardClassification c = t.new Tarot();
		exhaustiveSwitchWithoutEnumSupport(c);

	}

}
