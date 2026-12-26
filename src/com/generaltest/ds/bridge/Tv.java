package com.generaltest.ds.bridge;

public class Tv implements Device {

	private int volume = 20;
	@Override
	public void turnOn() {
		System.out.println("TV is On ");
	}

	@Override
	public void turnOff() {
	
		System.out.println("TV is Off ");
	}

	@Override
	public void setVolume(int percent) {
		this.volume = percent; 
		System.out.println("TV volumn set to "+volume);

	}

}
