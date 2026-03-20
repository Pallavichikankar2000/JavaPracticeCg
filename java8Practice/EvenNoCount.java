package com.java8Practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EvenNoCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l1=Arrays.asList(11,22,22,33,44,55,66);
		
		long countevno=l1.stream().filter(no->no%2==0).count();
		
		System.out.println(countevno);
		
		System.out.println("_________________________");
		
		
		int max=l1.stream().max(Integer::compare).get();
		System.out.println(max);
		
		System.out.println("_________________________");
		
		List<String> names=Arrays.asList("john","doe");
		
	     List<String> upper=	names.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(upper);
		
		System.out.println("_________________________");
		
		List<String> filter=names.stream().filter(n->n.startsWith("j")).toList();
		System.out.println(filter);
		
		System.out.println("_________________________");
		
		
		List<Integer> l2=Arrays.asList(1,2,2,3,3,4,5,5);
		Set<Integer> set=new HashSet<Integer>();
		
		System.out.println("_________________________");
		
		List<Integer> duplicates=	l2.stream().filter(n->!set.add(n)).toList();
		System.out.println(duplicates);
		
		System.out.println("___________ Unique______________");
		
		
		List<Integer> unique=l2.stream().distinct().toList();
		System.out.println(unique);
		
		List<Integer> firstThree=l2.stream().limit(3).skip(2).toList();
		System.out.println(firstThree);
		System.out.println("_________________________");
		
		int sum=l2.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum);
		
		System.out.println("_________________________");
		
		
	boolean allEven=	l2.stream().allMatch(n->n%2==0);
		System.out.println(allEven);
		
	
		System.out.println("____________________________________________________________");
		
	boolean anyDivisibleBy5=	l2.stream().anyMatch(n->n%2==0);
	
		System.out.println(anyDivisibleBy5);
		
		System.out.println("________________________________________________________________");
		
		List<Integer> sortedDesc=l2.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(sortedDesc);
		
		System.out.println("___________________________________________________________");
		
		double avg=l2.stream().mapToInt(Integer::intValue).average().orElse(0.0);
		//If the list is empty, it returns 0.0 instead of throwing an exception.
		System.out.println(avg);
		
		
		Map<Integer, List<String>> grouped= names.stream().collect(Collectors.groupingBy(String::length));
		
		System.out.println(grouped);

		System.out.println("___________________________________________________________");
		
	String joined=	names.stream().collect(Collectors.joining(","));
		System.out.println(joined);

		System.out.println("___________________________________________________________");
		
		
		
		List<Integer> numbers = Arrays.asList(10, 40, 30, 20, 50);
		
		Optional<Integer> no=numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println(no);
		
		System.out.println("________________________________________________-");
		List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana");

		Map<String, Long> wordCount = words.stream()
		    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

		
	}

}
