package com.generaltest.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class ThirdHighestNumberTest {

	public static void main(String[] args) {

    List<Integer> list = Arrays.asList(4,9,3,5,2);
    
    //Integer thirdHig = thirdHValue(list);
    //System.out.println(thirdHig);
   // Integer thirdHigestValue = findThirdHigestValue(list);
    //System.out.println(thirdHigestValue);
    list.sort(Collections.reverseOrder());
    if(list.size()>3) {
    	Integer t3higest = list.get(2);
    	System.out.println(" Third higest Value : "+t3higest);
    }else {
    	System.out.println("Not Suffisent value avilable ");
    }

	}

	//using stream jdk8
	private static Integer findThirdHigestValue(List<Integer> list) {
		
		return list.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().get();
	}

	//normal approach
	private static Integer thirdHValue(List<Integer> list) {
		
		TreeSet<Integer> treeSet = new TreeSet<>(Collections.reverseOrder());
		for(int i=0;i<list.size();i++) {
			treeSet.add(list.get(i));
		}
	
		Iterator<Integer> itr = treeSet.iterator();
		itr.next();
		itr.next();
		
		return itr.next();
	}

}
