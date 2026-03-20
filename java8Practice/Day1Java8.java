package com.java8Practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Day1Java8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//🟢 Level 1: Beginner Challenges (Streams & Lambdas Basics)

	//	Print even numbers from a list
	//	👉 Input: [1,2,3,4,5,6] → Output: [2,4,6]
		
		List<Integer> l1=Arrays.asList(11,22,33,44,55);
		
		List<Integer> even=l1.stream().filter(no->no%2==0).collect(Collectors.toList());
		System.out.println(even);
		
		//Find all strings starting with “A” and in uppercase
	//	👉 Input: ["apple","Avocado","banana","Apricot"] → Output: [AVOCADO, APRICOT]
		
		List<String> s1=Arrays.asList("apple","Avocado","banana","Apricot");
		List<String> frits=s1.stream().filter(e->e.startsWith("A")).map(e->e.toUpperCase()).collect(Collectors.toList());
		System.out.println(frits);
		
//
//		Find sum of all elements in a list using reduce()
//		👉 Input: [1,2,3,4] → Output: 10
		List<Integer> list=Arrays.asList(1,2,3,4);
		int sum=list.stream().reduce(0,Integer::sum);
		System.out.println(sum);

//		int sum = list.stream().mapToInt(Integer::intValue).sum();
		//list.stream().max(Integer::compare).ifPresent(System.out::println);

		
		//Find the maximum and minimum element from a list using streams.
		
	int max=	list.stream().max(Integer::compare).get();
	System.out.println(max);
	int min=list.stream().min(Integer::compare).get();
	System.out.println(min);

		//Convert list of strings to uppercase and sort alphabetically
	}

}
