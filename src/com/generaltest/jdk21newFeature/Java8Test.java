package com.generaltest.jdk21newFeature;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8Test {

	public static void main(String[] args) {
		
		int sum = Stream.of("ONE","TWO","THREE","FOUR","FIVE").mapToInt(s -> s.length()).peek(i->System.out.println(i)).filter(i -> i>3).sum();
        System.out.println("sum : "+sum);
        System.out.println("******************************");
        int sum1 = Stream.of("ONE","2","THREE","4","5")
        	    .flatMapToInt(s -> {
        	        try {
        	            return IntStream.of(Integer.parseInt(s));
        	        } catch (NumberFormatException e) {
        	            return IntStream.empty();
        	        }
        	    })
        	    .sum();
        System.out.println("sum1 :"+sum1);
        System.out.println("******************************");
        int sum2 = Stream.of("ONE","TWO","THREE","FOUR","FIVE").mapToInt(s -> NumberWord.valueOf(s).getValue()).peek(i->System.out.println(i)).sum();
        System.out.println("sum2 : "+sum2);
	}

}
