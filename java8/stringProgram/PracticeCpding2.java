package com.java8.stringProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PracticeCpding2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          
		System.out.println("sort list of string by ther length");
		
		List<String> list = Arrays.asList("java", "spring", "boot", "microservices");
		
		
	List<String> sortlist=	list.stream().sorted(Comparator.comparing(String::length)).toList();
		System.out.println(sortlist);
		
		//secong highest no
		List<Integer> list1 = Arrays.asList(10,20,30,40,50,40);

	    long no= list1.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		               
		               System.out.println(no);//40
		               
		         System.out.println("Find Numbers Starting With 1");
		               
		             List<String> l1=  list1.stream().map(String::valueOf).filter(e->e.startsWith("1")).toList();
		             System.out.println(l1);
		             
		             //. Merge Two Lists Using Stream
		             
		             List<Integer> list11=Arrays.asList(1,32,2,4);
		             
		             List<Integer> list22=Arrays.asList(1,32,2,4);
		             
		            List<Integer> result= Stream.concat(list11.stream(), list22.stream()).toList();
		           System.out.println(result);  
		           
		           
		           System.out.println("Group Strings by Length");
		            Map<Integer,List<String>> lp= list.stream().collect(Collectors.groupingBy(String::length));
		            System.out.println(lp); 
		            
		            //9. Partition Even and Odd Numbers
		            List<Integer> list222 = Arrays.asList(1,2,3,4,5,6);

		            Map<Boolean, List<Integer>> map =
		            list222.stream()
		                .collect(Collectors.partitioningBy(
		                        n -> n % 2 == 0));
		            
		            System.out.println(map);
		            
		            List<String> list7 = Arrays.asList("java","springboot","microservices");

		            String longest =
		            list7.stream()
		                .max(Comparator.comparing(String::length))
		                .get();
		               System.out.println(longest);
		               
		               
		               
		               
	}

}
