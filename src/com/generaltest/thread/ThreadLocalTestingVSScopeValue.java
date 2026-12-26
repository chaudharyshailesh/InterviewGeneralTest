package com.generaltest.thread;

public class ThreadLocalTestingVSScopeValue {
	private static ThreadLocal<String> threadLocal = new ThreadLocal<>();
	private static InheritableThreadLocal<String> inheritanceThreadLocal = new InheritableThreadLocal<>();
	private static ScopedValue<String> scopedValue = ScopedValue.newInstance();

	public static void main(String[] args) {
		
		threadLocalDemo();
		scopedValueDemo();

	}

	private static void threadLocalDemo() {
		System.out.println("***********threadLocalDemo************ ");
		try {
		threadLocal.set(" parent-thread-value ");
		System.out.println("Parent Thread Local current thread: " + Thread.currentThread().getName() + " Thread Local Value : "
				+ threadLocal.get());
		Thread childThread = new Thread(()->{
			threadLocal.set(" child-thread-value ");
			System.out.println(" Child Thread value: "+Thread.currentThread().getName()+" value : "+threadLocal.get());
		});
		childThread.start();
		}finally{
			threadLocal.remove();
		}
	}
	
	private static void scopedValueDemo() {
		System.out.println(" ****scopedValueDemo******** ");
			ScopedValue.where(scopedValue, "scoped-value-A-01").run(()->{
				System.out.println("Scoped Value A 01 current thread : " + Thread.currentThread().getName() + " Scoped Value : "
						+ scopedValue.get());
				ScopedValue.where(scopedValue, "scoped-value-A-02").run(()->{
					System.out.println(" Scoped Value A 02 current thread "+Thread.currentThread().getName()+" scoped value A 02 : "+scopedValue.get());
				});
			if(scopedValue.isBound()) {
				System.out.println(" out side scoped avlue A 02 : "+Thread.currentThread().getName()+" out side scoped value A 02 :"+scopedValue.get());
			}
			});
			if(scopedValue.isBound()) {
				System.out.println(" out side scoped avlue A 01 : "+Thread.currentThread().getName()+" scoped value A 01 :"+scopedValue.get());
			}
		
		

	}
	

}
