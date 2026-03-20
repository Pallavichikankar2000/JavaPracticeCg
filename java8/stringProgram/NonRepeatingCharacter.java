package com.java8.stringProgram;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String str="stress";
		 
	Map<Character, Long> map= str.chars().mapToObj(e->(char) e).
		        collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	
	System.out.println(map);
	
	
	Character c=map.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
		System.out.println(c);
	}

}
