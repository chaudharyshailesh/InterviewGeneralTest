package com.generaltest.examjdk21.practices.enums;

public class SwitchTest {
	
	private Condtition condtition;

	public SwitchTest(Condtition condtition) {
		super();
		this.condtition = condtition;
	}
	
	public String serve() {
		
		String result =
		switch(condtition) {
		
		case Condtition.HOT ->
			 "Warn too Hot";
		case Condtition.COLD ->
			 "Warn too Cold";
		case Condtition.WARM ->
			 "Just Its Ok";
		default ->
			 "its not found";
			
		
		};
		return result;
		
	}

}
