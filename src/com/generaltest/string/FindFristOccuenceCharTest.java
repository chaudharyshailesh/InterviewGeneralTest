package com.generaltest.string;

import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class FindFristOccuenceCharTest {

	public static void main(String[] args) {
		 
		String str = "swiss";
		Map<Character,Long> map=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(i->i,Collectors.counting()));

		System.out.println(map);
		Entry<Character, Long> c = map.entrySet().stream().filter(v->(v.getValue()==1)).findFirst().orElseGet(null);
		System.out.println(c);
	}

}
