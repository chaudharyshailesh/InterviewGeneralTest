package com.generaltest.ab;

public final class Electric extends Motor {
	
	public Electric() {};
	public Electric(int power) {
		super(power);
	}
   public void doWork() {
	   int availablePower = getPower();
   }
	
}
