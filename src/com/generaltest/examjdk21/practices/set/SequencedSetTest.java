package com.generaltest.examjdk21.practices.set;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SequencedSetTest {

	public static void main(String[] args) {
		SequencedSet<String> sss = new LinkedHashSet<>();
		sss.addFirst("E");
		sss.addLast("E");
		System.out.println(sss);
		
		//******************************
		SequencedSet<String> ss = new TreeSet<>();
		sss.addFirst("E");
		sss.addLast("E");
		System.out.println(ss);
		
		//******************************
				SortedSet<String> s = new TreeSet<>();
				sss.addFirst("E");
				sss.addLast("E");
				System.out.println(s);
	   //************************************
				SequencedMap<Integer, String> sc = new LinkedHashMap<>();
				
				SequencedSet<String> s1 = new TreeSet<>();
				

	}

}
