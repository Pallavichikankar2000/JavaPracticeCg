package com.java8Practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2Intermediate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Level 2: Intermediate Challenges (Collectors & Maps)
//
//		Count occurrences of each character in a string
//		👉 Input: "banana" → Output: {b=1, a=3, n=2}
		
		 String input="banana";
		 
		   Map<Character,Long> map=  input.chars().mapToObj(c-> (char) c)
		     .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   
		   System.out.println(map);
		   
Character c=map.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
System.out.println(c);
//		Find the first non-repeated character in a string
//		👉 Input: "swiss" → Output: 'w'

//		   
		   String input1="swiss";
//		   
	Map<Character,Long> map1=input1.chars().mapToObj(e  -> (char) e)                                              
	.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

//		   map1.entrySet()
//		   
		   
		   
		   
		   
//		Find all unique elements from a list
//		👉 Input: [1,2,2,3,4,4,5] → Output: [1,3,5]

List<Integer> l2=Arrays.asList(1,2,2,3,4,4,5);
//         List<Integer> uni=  l1.stream().distinct().toList();
//System.out.println(uni);//12345
                
//HashSet<Integer> set=new HashSet<Integer>();
//                          
//List<Integer> uni=l1.stream().filter(e-> set.add(e)).collect(Collectors.toList());
//System.out.println(uni);//12345

List<Integer> uni=l2.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).toList();
        System.out.println(uni);
        
        
//		Group words by their length
//		👉 Input: ["java","python","js","go"] → Output: {2=[js, go], 4=[java], 6=[python]}

List<String> words=Arrays.asList("java","python","js","go");
        Map<Integer, List<String>> grouplist= words.stream().collect(Collectors.groupingBy(String::length));
System.out.println(grouplist);


//
//		Find average of numbers greater than 10

List<Integer> nums = Arrays.asList(5, 10, 15, 20, 25);
Double avg=nums.stream().filter(e->e>10).mapToInt(Integer::intValue).average().orElse(0);
System.out.println(avg);



	}

}
