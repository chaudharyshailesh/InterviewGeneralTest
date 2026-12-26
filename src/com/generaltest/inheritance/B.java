package com.generaltest.inheritance;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

public class B extends A {
	public int add(int i,int j) throws FileNotFoundException, IOException {
		File f = new File("");
		ObjectOutputStream oi = new ObjectOutputStream(new FileOutputStream(f));
		throw new Exception();
	}
}
