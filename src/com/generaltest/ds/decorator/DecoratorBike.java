package com.generaltest.ds.decorator;

public class DecoratorBike extends BasicBike {

	private Bike bike;

	public DecoratorBike(Bike bike) {
		super();
		this.bike = bike;
	}

	@Override
	public void assambeBasicBike() {
		bike.assambeBasicBike();
	}
	
	
}
