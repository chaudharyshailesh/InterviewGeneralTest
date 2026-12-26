package com.stream.parallel;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayParllalStreamTest {

	public static void main(String[] args) {
		int[] a = {5, 1, 4, 2};
		int[] b = {3, 6};

		int[] c = IntStream.concat(Arrays.stream(a).sorted(), Arrays.stream(b).sorted())
		        .parallel()           
				.toArray();

		//Arrays.parallelSort(c);

		System.out.println(Arrays.toString(c));
	}

}
