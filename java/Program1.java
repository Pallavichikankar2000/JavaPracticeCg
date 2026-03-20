package com.java;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.core.CollectionFactory;

public class Program1 {

	public static void main(String[] args) {
		
		
		List<Integer> l1=Arrays.asList(11,22,33,44,55,66);
		
	List<Integer> evenno=	l1.stream().filter(e1->e1%2==0).collect(Collectors.toList());
System.out.println(evenno);

List<Integer> oddno=	l1.stream().filter(e1->e1%2!=0).collect(Collectors.toList());
System.out.println(oddno);

//=======================================================================================================================

String inputString = "Java Concept Of The Day";

  Map<Character, Long> charCountMap= inputString.chars()
		  .mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

//  Map<Character, Long> charCountMap = 
//          inputString.chars()
//                      .mapToObj(c -> (char) c)
//                      .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
System.out.println(charCountMap);
//	}

//System.out.println(==================================================================================);

//List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
//
//Map<String, Long> countno= stationeryList.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//
//System.out.println(countno);

}
}