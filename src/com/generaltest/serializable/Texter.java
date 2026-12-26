package com.generaltest.serializable;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.logging.Level;

public class Texter {

	public static void main(String[] args) throws Exception {
		Text t = new Text("Hello");
		try(ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("t.ser")) ){
			o.writeObject(t);
		}catch(IOException e) {
			
		}
		try(ObjectInputStream in = new ObjectInputStream(new FileInputStream("t.ser"))){
			t = (Text)in.readObject();
		}
		System.out.println(t);
		
	}
}
