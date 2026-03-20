package com.java8Durgesh;

import java.util.ArrayList;
import java.util.List;

import com.java8Practice.ForEach;

public class CollectionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list=new ArrayList<>();
		list.add(23);
		list.add(30);
		list.add(40);
		list.add(50);
		
		//shortcut
		list.forEach(System.out::println);
		//we can skip type like ->integer //item
		list.forEach((item)->{
			System.out.println(item);
		});
		
		
		//3 way
	//	list.forEach(CustomPrint::printValue);
		
	}

}

