package com.generaltest.ds.prototype;

import java.util.ArrayList;
import java.util.List;

public class BookShop implements Cloneable{
	private String shopName;
	private List<Book> books = new ArrayList<>();
	
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public List<Book> getBooks() {
		return books;
	}
	public void setBooks(List<Book> books) {
		this.books = books;
	}
	
	@Override
	protected BookShop clone() throws CloneNotSupportedException {
		BookShop bs = new BookShop();
		for(Book b : this.getBooks()) {
			bs.getBooks().add(b);
		}
		return bs;
	}
	@Override
	public String toString() {
		return "BookShop [shopName=" + shopName + ", books=" + books + "]";
	}
	
	public void loadBooks() {
		for(int i=0; i<10;i++) {
			Book book = new Book();
			book.setBookName("book"+i);
			book.setId(i);
			this.getBooks().add(book);		
			}
	}

}
