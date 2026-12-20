package com.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[]arg) {
		ArrayList<String> al = new ArrayList<>();
		al.add("rahul");
		al.add("sachin");
		al.add("kiran");
		al.add("pandey");
		al.add("patil");
		
		System.out.println("By using arraylist "+al);
		
		System.out.println("By using for each method");
		for(String list : al) {
			System.out.println(list);
		}
		System.out.println("By using iterator");
		Iterator<String> itr = al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
