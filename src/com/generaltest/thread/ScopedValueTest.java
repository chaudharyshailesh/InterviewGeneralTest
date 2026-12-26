package com.generaltest.thread;

public class ScopedValueTest {
	private static ScopedValue<String> scopedValue = ScopedValue.newInstance();

	public static void main(String[] args) {
		
		scopedValueExecutionThread();

	}

	private static void scopedValueExecutionThread() {
	System.out.println("********scopedValueExecutionThread **********");
	
	ScopedValue.where(scopedValue, "skc1").run(()->{
		process();
	});
	//scoped value unbounded this location
		//System.out.println(" scoped Value out side of thread : "+scopedValue.get());
	}

	private static void process() {
		if (scopedValue.isBound()) {
			String name = scopedValue.get();
			System.out.println(" process scoped value : " + name);
		}

	}

}
