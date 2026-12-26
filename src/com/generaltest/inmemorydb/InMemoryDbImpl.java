package com.generaltest.inmemorydb;

import java.util.Optional;

public class InMemoryDbImpl implements InMemoryDb {
	
	@Override
	public Optional<Integer> setOrins(String key, String value, int num) {

		return InMemoryDb.super.setOrins(key, value, num);
	}

	@Override
	public Optional<Integer> delete(String key) {
		
		return InMemoryDb.super.delete(key);
	}

	@Override
	public Optional<Integer> get(String key) {
		
		return InMemoryDb.super.get(key);
	}

	public static void main(String[] args) {
		

	}

}
