package com.generaltest.ab;

public non-sealed class Combustion extends Motor {
	private int exhaust;
	public Combustion(int power) {
	super(power);
	}
	
	public void doWork() {
		int availablePower = getPower();
		exhaust++;
	}

}
