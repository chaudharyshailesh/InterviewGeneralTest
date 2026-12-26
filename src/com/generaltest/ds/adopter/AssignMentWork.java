package com.generaltest.ds.adopter;

public class AssignMentWork {
	private Pen pen;

	public Pen getPen() {
		return pen;
	}

	public void setPen(Pen pen) {
		this.pen = pen;
	}

	public void writeAssignment(String str){
		pen.write(str);
	}
	
}
