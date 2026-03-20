package com.java8.stringProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class PracticeCoding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//find duplicate element
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,2,3,6);
		
		
		   HashSet<Integer>  set=new HashSet<Integer>();
		   
		  List<Integer> duplicate= list.stream().filter(e-> !set.add(e)).collect(Collectors.toList());
		  System.out.println(duplicate);//       2,3  //[1, 2, 3, 4, 5, 6]
		  
		  
		  //even no
		  
		       List<Integer> even=  list.stream().filter(e->e%2==0).collect(Collectors.toList());
		       System.out.println(even);  
		       //odd no
		       

		       List<Integer> odd=  list.stream().filter(e->e%2!=0).collect(Collectors.toList());
		       System.out.println(odd); 
		       
		       
		       //max
		       
		    int max=   list.stream().max(Integer::compare).get();
		       System.out.println(max);
		       
		       
		       int min=   list.stream().min(Integer::compare).get();
		       System.out.println(min);
		       
		       
		       long count=list.stream().count();
		       System.out.println(count);
		       
		       
		     List<Integer> sort=  list.stream().sorted().toList();
		     System.out.println(sort);
		     
		     List<Integer> des=  list.stream().sorted(Comparator.reverseOrder()).toList();
		     System.out.println(des);
		     
		     
		     List<String> names = Arrays.asList("ram","shyam","mohan");

		     List<String> upper=  names.stream().map(String::toUpperCase).toList();
		     System.out.println(upper);
		     
		     //find first
		     
		    int firstno= list.stream().findFirst().get();
		    System.out.println(firstno);
		    
		    //sum
		    
		    int sum=list.stream().mapToInt(Integer::intValue).sum();
		    System.out.println(sum);
		    
		    //avg
		    
		    OptionalDouble avg=list.stream().mapToInt(Integer::intValue).average();
		    System.out.println(avg);
		    
		    
		    
		    
		    
		    
		    
		    
	}

}
