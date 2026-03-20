package com.java8Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day3practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		List<Integer> l1=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		
	List<Integer> even=	l1.stream().filter(e-> e%2 == 0).collect(Collectors.toList());
		
		System.out.println(even);
	int sum=	l1.stream().filter(e-> e%2 == 0).mapToInt(e -> e).sum();
		System.out.println("sum : " +sum);
		
	
		
	

		
	
	OptionalDouble aver=	l1.stream().mapToInt(e -> e).average();
		System.out.println("aver : " +aver);
		
		
	int max=	l1.stream().max(Integer::compare).get();
	System.out.println("max :" + max);
	
	
	int min=l1.stream().min(Integer::compare).get();
	System.out.println("min : " + min);
		
		
//		l1.stream()
//		  .filter(e -> e % 2 == 0)
//		  .forEach(System.out::println);
		
		
//		“Find duplicate elements in a list using Java 8 Streams.”
		
		Set<Integer> set=new HashSet<Integer>();
		
		List<Integer> dup=l1.stream().filter(n -> !set.add(n)).collect(Collectors.toList());
		System.out.println(dup);
		
//		Find the first non-repeated character in a string using Java 8 Streams?
		
		
		String name="pallavi";
		
		Map<Character, Long> charcount1=name.chars().mapToObj(e -> (char) e).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(charcount1);
		
		
		char c=charcount1.entrySet().stream().filter(entry -> entry.getValue()==1)
		.map(entry->entry.getKey())
		.findFirst().get();
		System.out.println(c);
		
	
	
	
	//Find the second highest number from a list using Java 8 Streams.
	
	List<Integer> list2=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
	
            
       int  sechighest=  list2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
       
       System.out.println(sechighest);

       
       
       //Q5: Find the frequency of each word in a string using Java 8 Streams.
       
       
       String nam="Rohan";
       
       
      Map<Character, Long> m= nam.chars().mapToObj(e ->(char) e)
    		  .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
      System.out.println(m);
      
      
      
      List<Integer> l2= Arrays.asList(5, 2, 8, 1, 9, 3, 7);

      int n = 3; // for example, 3rd smallest

      int nthSmallest = l2.stream()
                          .sorted()     // ascending order → [1,2,3,5,7,8,9]
                          .skip(n - 1)  // skip first (n-1) elements
                          .findFirst()  // pick the next element
                          .get();

      System.out.println(n + "rd Smallest : " + nthSmallest); //3
  }

}
