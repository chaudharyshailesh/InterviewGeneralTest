package com.generaltest.resources;

import java.io.PrintStream;

public class TryWithResourcesNotUse {

	public static void main(String[] args) {
		/*
		 * System.out is a PrintStream, but you should NOT use it in try-with-resources
		 * because closing it will close the standard output stream for the whole JVM
		 */
		// ⚠ Dangerous
		try(PrintStream ps = System.out){
			ps.println("Hello");
		}
		 System.out.println("After try block"); // ❌ Problem
		
	}

	
}
