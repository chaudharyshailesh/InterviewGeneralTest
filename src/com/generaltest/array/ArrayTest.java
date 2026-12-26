package com.generaltest.array;

public class ArrayTest {

	public static void main(String[] args) {
		String [] names = {"Mary","Jane","Ann","Tom"};
		int i = 0;
		String name = null;
		while(names.length>i) {
			i++;
			if(names[i].length()==3)
				if(names[i].indexOf('a')==-1) {
					break;
				}
				name = names[i];
				continue;
		}
		System.out.println(name);
		
	}

}
