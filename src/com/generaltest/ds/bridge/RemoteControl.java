package com.generaltest.ds.bridge;

public abstract class RemoteControl {
	
	protected Device device;

	public RemoteControl(Device device) {
		super();
		this.device = device;
	}
	
	public abstract void togglePower();
	public abstract void volumeUp();

}
