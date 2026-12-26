package com.generaltest.examjdk21.practices.list;

import java.util.ArrayList;
import java.util.SequencedCollection;

public class SequencedTestList {

	public static void main(String[] args) {
		 
	  SequencedCollection<String> s = new ArrayList<>();
	  s.addFirst("B");
	  s.addLast("C");
	  s.addLast("E");
	  s.addFirst("A");
	  System.out.println(s);

	}

}
