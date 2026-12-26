package com.generaltest.ds.decorator;

public class ClienDecoratorTest {

	public static void main(String[] args) {
		System.out.println("**************Basic Bike**********************");
		Bike basicBike = new BasicBike();
		basicBike.assambeBasicBike();
		System.out.println("************Sport Bike************************");
		Bike sportBike = new SportBike(basicBike);
		sportBike.assambeBasicBike();
		System.out.println("****************Luxury Bike********************");
		Bike luxuryBike = new LuxuryBike(sportBike);
		luxuryBike.assambeBasicBike();
		System.out.println("**************end**********************");

	}

}
