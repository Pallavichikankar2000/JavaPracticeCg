
package com.java8.stringProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			
		List<Integer> l1=Arrays.asList(2,3,4,5,5);
		List<Integer> l2=Arrays.asList(1,2,3,9);
		   Set<Integer> set=new HashSet<>();
		   
		   List<Integer> list=l1.stream().filter(n-> !set.add(n)).toList();
		   System.out.println(list);//5
		   
		   List<Integer> even=l1.stream().filter(no->no%2==0).toList();
		   System.out.println(even);//2,4
		   
		   
		  int max= l1.stream().max(Integer::compare).get();
		  System.out.println(max);//5
		  
		  int sum=l1.stream().mapToInt(Integer::intValue).sum();
		  System.out.println(sum);//19
		  
		  
		  double avg=l1.stream().mapToInt(Integer::intValue).average().getAsDouble();//3.8
		  System.out.println(avg);
		  
		              List<Integer> common =   l1.stream().filter(l2::contains).collect(Collectors.toList());
		             System.out.println(common);//2,3
		             
		             
		             List<String> name=Arrays.asList("pallavi","rohan","beautifull");
		            String longest= name.stream().max(Comparator.comparing(String::length)).get();
		            System.out.println(longest);//beautiful
		            
		            //convert list to map
		            
		            Map<String, Integer> map=name.stream().collect(Collectors.toMap(Function.identity(), String::length));
		            
		            System.out.println(map);//{rohan=5, pallavi=7, beautifull=10}
	}

}
