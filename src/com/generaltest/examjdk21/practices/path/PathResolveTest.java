package com.generaltest.examjdk21.practices.path;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathResolveTest {

	public static void main(String[] args) {
		 
		Path p1 = Paths.get("div1/div2/test.txt");
		Path p2 = Paths.get("div3/test.txt");
		System.out.println(p1.resolve(p2));
		System.out.println(p2.toAbsolutePath());

	}

}
