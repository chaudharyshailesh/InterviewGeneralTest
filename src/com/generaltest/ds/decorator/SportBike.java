package com.generaltest.ds.decorator;

public class SportBike extends DecoratorBike {
	
	public SportBike(Bike bike) {
		super(bike);
	}
	
	@Override
	public void assambeBasicBike() {
		super.assambeBasicBike();
		System.out.println("Adding feature of sport bike...");
	}

}
