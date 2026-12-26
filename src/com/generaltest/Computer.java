package com.generaltest;

public class Computer {
	int x = 12;
    static int y;
	public static void main(String[] args) {
		Computer c = new Computer();
		y = c.x;
		y = c.computer(c.x);
		System.out.println(y);

	}
	int computer(int z) {
		z = 6;
		return y/z;
	}

}
