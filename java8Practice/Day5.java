package com.java8Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		//non repeating character

		String input="swiss";
		
		Map<Character, Long> ch=input.chars().mapToObj(e-> (char) e)
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		
	         Character p= ch.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
	           System.out.println(p);
	           
	           
	           System.out.println("____________=============================================================__");
	           
	           int[] arr= {22,33,55,66,33,22};
	           
	           HashSet<Integer> set=new HashSet<Integer>();
	           
	            for(int num:arr) {
	            	
	            	if( !set.add(num)) {
	            		System.out.println(num);
	            	}
	            }
	            
	            
	            
	            
	            
	           List<Integer> l1=Arrays.asList(11,22,33,44,55,66);
	           
	            List<Integer> even=l1.stream().filter(e->e%2==0).collect(Collectors.toList());
	            System.out.println(even);
	            
	            
	            String name="pallavi";
	            
	            
	           Map<Character, Long> fre= name.chars()
	        		   .mapToObj(c-> (char) c)
	        		   .collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
	            
	        		   
	        		   System.out.println(fre);
	            
	}

}
