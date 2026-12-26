package com.generaltest.ds.composit;

public class CompositTest {

	public static void main(String[] args) {
		Component hd = new Leaf(4000,"HDD");
		Component mouse = new Leaf(350,"Mouse");
		Component monitor = new Leaf(3200,"Monitor");
		Component ram  = new Leaf(1500,"RAM");
		Component cpu = new Leaf(5000,"CPU");
		
		Composit mb = new Composit("MotherBoard");
		Composit peri = new Composit("Peri");
		Composit cabinet = new Composit("Cabinet");
		Composit computer = new Composit("Computer");
		
		mb.addComponent(cpu);
		mb.addComponent(ram);
		peri.addComponent(mouse);
		peri.addComponent(monitor);
		cabinet.addComponent(hd);
		cabinet.addComponent(mb);
		computer.addComponent(peri);
		computer.addComponent(cabinet);
		//ram.showPrice();
		computer.showPrice();
		}

}
