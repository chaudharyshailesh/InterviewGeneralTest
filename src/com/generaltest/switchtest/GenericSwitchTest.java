package com.generaltest.switchtest;

public class GenericSwitchTest {

	// As of Java 21
	sealed interface I<T> permits A, B {}
	final class A<X> implements I<String> {}
	final class B<Y> implements I<Y> {}

	static int testGenericSealedExhaustive(I<Integer> i) {
	    return switch (i) {
	        // Exhaustive as no A case possible!
	        case B<Integer> bi -> 42;
	    };
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
