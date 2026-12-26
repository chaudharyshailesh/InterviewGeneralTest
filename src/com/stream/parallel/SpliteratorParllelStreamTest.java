package com.stream.parallel;

import java.util.Random;
import java.util.Spliterator;

public class SpliteratorParllelStreamTest {

	public static void main(String[] args) {
		Spliterator<Integer> s1 = new Random().ints(10,0,10).spliterator();
		s1.tryAdvance(v -> System.out.print(v));
		Spliterator s2 = s1.trySplit();
		if(s2==null) {
			System.out.println(" do not split ");
		}else {
			s1.forEachRemaining(v1 -> System.out.print(v1));
			s2.forEachRemaining(v2 -> System.out.print(v2));
		}
	}

}
