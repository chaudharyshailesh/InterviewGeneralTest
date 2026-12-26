package com.generaltest.switchtest;

public class CharSequenceSwitch {

	static void first(Object obj) {
	    switch (obj) {
	        case String s ->
	            System.out.println("A string: " + s);
	        case CharSequence cs ->
	            System.out.println("A sequence of length " + cs.length());
	        default -> {
	            break;
	        }
	    }
	}
	public static void main(String[] args) {
		String name ="SKC";
		first(name);

	}

}
