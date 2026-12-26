package com.generaltest;

public class Message {
	static String txt = "A"; 
	static {txt +="B";}
	{txt +="C";}
	
	Message(){
		txt +="D";
	}
	Message(String txt){
		this();
		this.txt += txt;
	}
	

	public static void main(String[] args) {
		
      new Message();
      new Message("E");
      System.out.println(Message.txt);
	}

}
