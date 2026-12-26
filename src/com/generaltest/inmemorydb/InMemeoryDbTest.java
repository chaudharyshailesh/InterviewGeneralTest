package com.generaltest.inmemorydb;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemeoryDbTest {
	private static class Record{
		String value;
		int number;
		Record(String value, int number){
			this.value = value;
			this.number = number;
		}
		@Override
		public String toString() {
			return String.format("(%s,%d)", value, number);
		}
		
		
	}

	private final Map<String, Record> storage = new ConcurrentHashMap<>();

	public Optional<Integer> setOrIns(String key, String value, int num) {
		if (key == null) {
			return Optional.empty();
		}
		Record update = storage.compute(key, (k, existing) -> {
			if (existing == null) {
				return new Record(value, num);
			} else {
				existing.number += num;
				return existing;
			}

		});
		return Optional.of(update.number);
	}
	
	public Optional<String> get(String key){
		return Optional.ofNullable(storage.get(key)).map(Record::toString);
		
	}
	public Optional<String> delete(String key){
		return Optional.ofNullable(storage.remove(key)).map(Record::toString);
		
	}

	public static void main(String[] args) {
		InMemeoryDbTest inMemoryDb = new InMemeoryDbTest();
		
		inMemoryDb.setOrIns("A", "Apple", 10);
		inMemoryDb.setOrIns("A", "Apple", 15);
		System.out.println("get A : "+inMemoryDb.get("A").orElse("Not found"));
		System.out.println("Get B: " + inMemoryDb.get("B").orElse("Not Found"));
		Optional<String> removed = inMemoryDb.delete("A");
		removed.ifPresent(val->System.out.println("remove value : "+val));
		System.out.println("Get A after delete: " + inMemoryDb.get("A").isPresent());
	}

}
