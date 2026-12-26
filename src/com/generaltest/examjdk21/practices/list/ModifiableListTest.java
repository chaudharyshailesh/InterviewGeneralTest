package com.generaltest.examjdk21.practices.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModifiableListTest {

	public static void main(String[] args) {
		 List<String> list = new ArrayList<>();
		 list.add("Apple");
		 list.add("Mango");
		 try {
		 list = Collections.unmodifiableList(list);
		 list.add("Jackfruit");
		 }catch(Exception e) {
			 System.out.println("Error");
		 }
		 System.out.println(list);

	}

}
