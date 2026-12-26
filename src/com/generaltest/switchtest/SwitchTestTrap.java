package com.generaltest.switchtest;

class A {}
class B extends A {}
sealed interface I permits C, D {}
final class C implements I {}
final class D implements I {}
record Pair<T>(T x, T y) {}
public class SwitchTestTrap {

	static Pair<A> p1;
	static Pair<I> p2;
	public static void main(String[] args) {
		/*
		String str = null;
		
		switch(str) {
		case null:
			System.out.println("null");
		default:
			System.out.println("D");
		case "A":
			System.out.println("A");
		case "B":
			System.out.println("B");
			*/
		/*int x=2;
		String s= switch(x) {
		case 1 ->"A";
		case 2 ->{ 
			System.out.print("B");
			yield "C";
		}
		default ->"D";
		
		};
		System.out.println(s);
		*/
		/*
		 * int x = 6;
		 * 
		 * switch (x) { default: System.out.print("E"); case 1, 2:
		 * System.out.print("A"); case 3: System.out.print("B"); case 4:
		 * System.out.print("C"); case 5: System.out.print("D"); }
		 */


		switch (p1) {                 // Error!
	    case Pair<A>(A a, B b) -> System.out.println();
	    case Pair<A>(B b, A a) -> System.out.println();
		default -> throw new IllegalArgumentException("Unexpected value: " + p1);
	}
	}

}
