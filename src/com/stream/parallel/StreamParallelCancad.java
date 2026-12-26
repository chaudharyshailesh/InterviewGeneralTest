package com.stream.parallel;

import java.util.Arrays;
import java.util.stream.IntStream;

public class StreamParallelCancad {

	public static void main(String[] args) {
		/*
		 * IntStream.concat(IntStream.of(3,5,7, 1), IntStream.of(2,10,8,9, 4)) .sorted()
		 * .parallel() .forEach(System.out::println);
		 */
		/*
		 * IntStream.concat(IntStream.of(3,5,7, 1), IntStream.of(2,10,8,9, 4))
		 * .parallel() .sorted() .forEach(System.out::println);
		 */

		/*
		 * IntStream.concat(IntStream.of(3,5,7, 1), IntStream.of(2,10,8,9, 4))
		 * .parallel() .sorted() .forEachOrdered(System.out::println);
		 */
		int [] a= {3,5,7,4, 1};
		int [] b= {2,10,8,9, 4};
		
		int [] result = IntStream.concat(Arrays.stream(a),Arrays.stream(b)).parallel().sorted().toArray();
		System.out.println(Arrays.toString(result));
	}

}
