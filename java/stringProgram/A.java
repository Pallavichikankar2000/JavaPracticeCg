package com.java.stringProgram;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program to find the first non-repeated character in a given string.
		 
		//"stress"
		
		String input="stress";
		
		   Map<Character, Long> map=  input.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		   
//		   System.out.println(map);
		   
		   
		  Character firstNonRepeated= map.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
		  
		  System.out.println(firstNonRepeated);
		
	}

}
