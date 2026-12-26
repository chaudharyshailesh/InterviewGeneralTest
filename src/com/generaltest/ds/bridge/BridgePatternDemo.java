package com.generaltest.ds.bridge;

public class BridgePatternDemo {

	public static void main(String[] args) {
		Device tv = new Tv();
		RemoteControl br = new BasicRemote(tv);
		br.togglePower();
		System.out.println("______________________");
		Device r = new Radio();
		AdvancedRemote abr = new AdvancedRemote(r);
		abr.togglePower();
		abr.mute();
	}

}
