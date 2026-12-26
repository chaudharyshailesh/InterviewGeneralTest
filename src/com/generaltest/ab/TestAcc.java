package com.generaltest.ab;

public class TestAcc {
	enum CaseMode { UPPER, LOWER, NONE }
	
	record TextCommand(String text, CaseMode mode) {}

	public void process(Object obj) {
	    if (obj instanceof TextCommand(String t, CaseMode m)) {
	        String output = switch (m) {
	            case UPPER -> t.toUpperCase();
	            case LOWER -> t.toLowerCase();
	            case NONE  -> t;
	        };
	        System.out.println(output);
	    }
	}
	public static void main(String[] args) {
		
		String[] inputs = {"Hello", "my name is shailesh", "THANKS"};
		TestAcc t = new TestAcc();
		t.process(t);
	}

}
