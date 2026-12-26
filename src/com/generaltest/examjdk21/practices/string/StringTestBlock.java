package com.generaltest.examjdk21.practices.string;

import java.util.ArrayList;

public class StringTestBlock {

	public static void main(String[] args) {
		
		String name = "\\t";
		var list = new ArrayList<>();
		list.add(23);
		list.add("24");
		System.out.println(list);
		System.out.println("*******************");
		
		
		String s1= "Java Program";
		String s2= """
				Java Program
				""";
		String s21= """
				 Java Program
				""";
		String s3= new String("""
				Java Program
				""");
		System.out.println(s1.equals(s2));//false
		System.out.println(s1.equals(s3));//false
		System.out.println(s2.equals(s3));//true
		System.out.println(s2.intern().equals(s3.intern()));//true
		System.out.println(s1.intern().equals(s2.intern()));//false
		System.out.println(s2.intern().equals(s3.intern()));//true
		
		System.out.println(s2.intern().equals(s21.intern()));//false
		System.out.println(s1.intern().equals(s21.intern()));//false
		System.out.println(s2.equals(s3));//true
		System.out.println(s21.equals(s3));//false

	}

}
