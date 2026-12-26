package com.generaltest;

public class Resource implements AutoCloseable{

	private boolean ok;
	public void dothings(boolean ok) {
		this.ok = ok;
		if(!ok) throw new NotOkException("not ok");
		System.out.println("ok");
	}
	@Override
	public void close() throws Exception {
		if(!ok) throw new Exception("error");
		System.out.println("closed");
		
	}

	

}
