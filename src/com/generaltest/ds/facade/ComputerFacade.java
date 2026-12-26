package com.generaltest.ds.facade;

public class ComputerFacade {
	
	private CPU cpu = new CPU();
	private Memory memory = new Memory();
	
	void startComputer() {
		cpu.start();
		memory.load();
	}

}
