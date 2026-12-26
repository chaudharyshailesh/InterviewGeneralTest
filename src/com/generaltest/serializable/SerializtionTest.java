package com.generaltest.serializable;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

class Emp implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	private int age;
	
	  Emp(String name, int age){
		  this.name = name;
		  this.age = age;
	  }

	@Override
	public String toString() {
		return "Emp [name=" + name + ", age=" + age + "]";
	}
	  
	
}
public class SerializtionTest {
	public static Logger log = Logger.getLogger(SerializtionTest.class.getName());

	public static void main(String[] args) {
		log.log(Level.FINE, "invoking SerializtionTest {} ");
		System.out.println("**************start*************");
		List<Emp> list = new ArrayList<>();
		Emp e1 = new Emp("shailesh",35);
		Emp e2 = new Emp("suman",32);
		Emp e3 = new Emp("srishti",4);
		Emp e4 = new Emp("samayra",7);
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		
		try(ObjectOutputStream st = new ObjectOutputStream(new FileOutputStream("com.generaltest.serializable.abc.txt")) ){
			st.writeObject(list);
		}catch(IOException e) {
			log.log(Level.FINE,"IOException : ",e);
		}
		
		log.log(Level.FINE, "end writer file  {} ");
		System.out.println("**************end*************");
		
		try (ObjectInputStream oi = new ObjectInputStream(new FileInputStream("com.generaltest.serializable.abc.txt"))) {
			System.out.println("**************start read object*************");
			List<Emp> empList  = (List<Emp>)oi.readObject();
			System.out.println("empList : "+empList);
		} catch (IOException | ClassNotFoundException e) {
			log.log(Level.FINE, "IOException : ", e);
		}
	}

}
