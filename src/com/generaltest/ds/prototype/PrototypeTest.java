package com.generaltest.ds.prototype;

public class PrototypeTest {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		BookShop bs = new BookShop();
		bs.setShopName("Chanderbhan");
		bs.loadBooks();
		
		BookShop bs1 = (BookShop) bs.clone();
		bs.getBooks().remove(2);
		bs1.setShopName("Praddep");
		System.out.println(bs);
		System.out.println(bs1);
	
	}

}
