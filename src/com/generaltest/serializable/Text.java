package com.generaltest.serializable;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Text implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static int maxLength = 10;
	private String value;
	private transient int length;
	public Text(String value) {
		if(value.length()<maxLength) {
			this.value = value;
			this.length = value.length();
		}
	}
	private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
		in.defaultReadObject();
		length = value.length();
	}
	public String toString() {
		return value +" "+length+" "+maxLength;
	}
	

}
