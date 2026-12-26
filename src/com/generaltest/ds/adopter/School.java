package com.generaltest.ds.adopter;

public class School {

	public static void main(String[] args) {
		
		Pen p = new PenAdopter();
		AssignMentWork aw = new AssignMentWork();
		aw.setPen(p);
		aw.writeAssignment("I am bit tired to write assignment ");
	}

}
