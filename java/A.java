package com.java;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String inputString = "swiss";

		  Map<Character, Long> charCountMap= inputString.chars()
				  .mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));


		System.out.println(charCountMap);
		
		
		
		System.out.println("________________________________");
		
		 Character firstNonRepeatedChar = charCountMap.entrySet()
                 .stream()
                 .filter(entry -> entry.getValue() == 1)
                 .map(entry -> entry.getKey())
                 .findFirst()
                 .get();

System.out.println(firstNonRepeatedChar);
		
		
//			}
	}

}
