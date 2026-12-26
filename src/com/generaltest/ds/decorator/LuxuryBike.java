package com.generaltest.ds.decorator;

public class LuxuryBike extends DecoratorBike {

	public LuxuryBike(Bike bike) {
		super(bike);
	}

	@Override
	public void assambeBasicBike() {
		super.assambeBasicBike();
		System.out.println("Adding feature of Luxury bike ...");
	}
	
	

}
