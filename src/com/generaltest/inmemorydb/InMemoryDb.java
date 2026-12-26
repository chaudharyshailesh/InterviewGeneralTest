/**
 * 
 */
package com.generaltest.inmemorydb;

import java.util.Optional;

/**
 * 
 */
public interface InMemoryDb {
	
	default Optional<Integer> setOrins(String key, String value, int num){
		
		return Optional.empty();
	}
	
	
	default Optional<Integer> delete(String key){
		
		return Optional.empty();
		
	}
	

	default Optional<Integer> get(String key){
		
		return Optional.empty();
		
	}

}
