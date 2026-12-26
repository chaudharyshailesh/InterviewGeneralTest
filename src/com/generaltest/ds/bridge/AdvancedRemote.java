package com.generaltest.ds.bridge;

public class AdvancedRemote extends BasicRemote {

	public AdvancedRemote(Device device) {
		super(device);
	}

	@Override
	public void togglePower() {
		System.out.println("Advance Remote : Power Button Process");
		device.turnOn();
	}

	@Override
	public void volumeUp() {
		System.out.println("Advance Remote : Volume Up Process");
		device.setVolume(50);
	}

	public void mute() {
		System.out.println("Advance Remote: Volume on mute ");
		device.setVolume(0);
	}
}
