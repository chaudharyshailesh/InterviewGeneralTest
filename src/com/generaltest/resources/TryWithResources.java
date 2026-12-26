package com.generaltest.resources;

import java.io.FileNotFoundException;
import java.io.PrintStream;

public class TryWithResources {

	public static void main(String[] args) {
		
		try (PrintStream ps = new PrintStream("file.txt")) {
		    ps.println("Hello File");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}

}
