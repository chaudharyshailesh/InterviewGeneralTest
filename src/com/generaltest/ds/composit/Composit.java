package com.generaltest.ds.composit;

import java.util.ArrayList;
import java.util.List;

public class Composit implements Component {
	String name;
	List<Component> components = new ArrayList<>();

	public Composit(String name) {
		super();
		this.name = name;
	}

	@Override
	public void showPrice() {
		System.out.println(name);
		for(Component com : components) {
			com.showPrice();
		}
		
	}
	
	public void addComponent(Component com) {
		components.add(com);
	}

}
