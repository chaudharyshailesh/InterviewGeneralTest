package com.generaltest.ds.bridge;

public class Radio implements Device {
	
	private int volumn = 10;

	@Override
	public void turnOn() {
		System.out.println("Radio is On ");
	}

	@Override
	public void turnOff() {
		System.out.println("Radio is Off ");
	}

	@Override
	public void setVolume(int percent) {
		this.volumn = percent;
		System.out.println("Radio Volumn is "+volumn);
	}

}
