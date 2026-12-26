package com.generaltest;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public record Food(String name, int calories) {
 
	
	public static void main(String[] args) {
		
		List<Food> menu = Arrays.asList(new Food("Apple",200),
				new Food("Apple",200),
				new Food("Banana",400),
				new Food("Cake",800),
				new Food("Cake", 900),
				new Food("Donut",700),
				new Food("Donut",600));
		menu.stream().collect(Collectors.groupingBy(f->f.name(),Collectors.averagingDouble(f->f.calories())))
.entrySet().stream().sorted((e1,e2)->e1.getValue().compareTo(e2.getValue())).forEach(e->System.out.println(e.getKey()+"\t"+e.getValue()));
		
		System.out.println("***********************");
		Food [] foods = {
		new Food("Apple",200),
		new Food("Banana",400),
		new Food("Cake",800),
		new Food("Donut",700)};
		Food f = IntStream.generate(()->ThreadLocalRandom.current().nextInt(foods.length-1)).limit(10).mapToObj(i->foods[i]).max((f1,f2) -> f1.calories()-f2.calories()).get();
		Food f1 = IntStream.generate(()->ThreadLocalRandom.current().nextInt(foods.length-1)).mapToObj(i->Foods[i]).sorted((f1,f2) -> f1.calories()-f2.calories()).findFirst().get();
		Food f2 = IntStream.generate(()->ThreadLocalRandom.current().nextInt(foods.length-1)).limit(10).mapToObj(i->Foods[i]).sorted((f1,f2) -> f1.calories()-f2.calories()).findFirst().get();
		Food f3 = IntStream.generate(()->ThreadLocalRandom.current().nextInt(foods.length-1)).mapToObj(i->Foods[i]).min((f1,f2) -> f1.calories()-f2.calories()).get();
		
	}
}
