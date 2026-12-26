package com.generaltest.ds.bridge;

public class BasicRemote extends RemoteControl{

	public BasicRemote(Device device) {
		super(device);
	}

	@Override
	public void togglePower() {
		System.out.println("Basic Remote : Power Button Process ");
		device.turnOn();
	}

	@Override
	public void volumeUp() {
		System.out.println("Basic Remote : Volume Up process");
		device.setVolume(50);
	}

}
