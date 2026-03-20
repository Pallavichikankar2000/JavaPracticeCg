package com.java8Practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day3Advancedchallenge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		🔵 Level 3: Advanced Challenges (Complex Stream Logic)
//
//		Find the second highest number from a list
//		👉 Input: [5, 9, 11, 2, 8, 21, 1] → Output: 11

	List<Integer> l1=Arrays.asList(5, 9, 11, 2, 8, 21, 1);
	               int num= l1.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	               System.out.println(num);
		
//		Find frequency of words in a sentence
//		👉 Input: "Java is great and Java is fun" → Output: {Java=2, is=2, great=1, and=1, fun=1}

	               String input="Java is great and Java is fun";
	         
	               
	               
	               Map<String, Long> wordCount = Arrays.stream(input.split(" "))
	                       .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

	               System.out.println(wordCount);
	               
//	               1️⃣ sentence.split(" ")
//
//	               This splits the sentence into words based on spaces.
//	               👉 Example:
//	               "Java is great and Java is fun" → ["Java", "is", "great", "and", "Java", "is", "fun"]
//
//	               2️⃣ Arrays.stream(...)
//
//	               Converts the array of words into a Stream.
//	               That allows you to use Stream operations like map, filter, and collect.
	               
//		Sort a list of employees by salary and then by name using Comparator.comparing().
	               
	               
	               

//		Find duplicate elements from a list using streams
	               List<Integer> l2=Arrays.asList(5, 9,8,9, 11, 2, 8, 21, 1);
	               
	               HashSet<Integer> set=new HashSet<Integer>();
	               
	                    List<Integer> list=  l2.stream().filter(e->!set.add(e)).toList();
	               
	               System.out.println(list);

//		Reverse each word in a sentence using streams
//		👉 Input: "Java is cool" → Output: "avaJ si looc"
	               
	               
	               String sentence="Java is cool";
	               
	               StringBuilder answer=new StringBuilder();
	               
	               String[] arr=sentence.split("");
	               
	               for(int i=arr.length-1;i>=0;i--) {
	            	   
	            answer.append(arr[i]);
	            
	            if(i!=0) {
	            	answer.append("");
	            }
	               }
	               System.out.println(answer);
	           //looc si avaJ    
	               System.out.println("_____________");
	               
	               String sentence1 = "Java is cool";
	               String[] words = sentence1.split(" "); // Split by space
	               StringBuilder reversedSentence = new StringBuilder();

	               for (String word : words) {
	                   String reversedWord = new StringBuilder(word).reverse().toString();
	                   reversedSentence.append(reversedWord).append(" ");
	               }

	               // Trim extra space at the end
	               System.out.println(reversedSentence.toString().trim());
	               //avaJ si looc
	           
	}
	//Sort a list of employees by salary and then by name using Comparator.comparing().
	
	
	//Sort a list of employees by salary and then by name using Comparator.comparing().
//	import java.util.*;
//
//	class Employee {
//	    String name;
//	    double salary;
//
//	    Employee(String name, double salary) {
//	        this.name = name;
//	        this.salary = salary;
//	    }
//
//	    @Override
//	    public String toString() {
//	        return name + " - " + salary;
//	    }
//	}
//
//	public class EmployeeSortExample {
//	    public static void main(String[] args) {
//
//	        // Step 1: Create list of employees
//	        List<Employee> employees = new ArrayList<>();
//	        employees.add(new Employee("Rita", 40000));
//	        employees.add(new Employee("Amit", 50000));
//	        employees.add(new Employee("Neha", 40000));
//	        employees.add(new Employee("Vikas", 60000));
//
//	        // Step 2: Sort employees by salary, then by name
//	        employees.sort(Comparator
//	                .comparingDouble((Employee e) -> e.salary) // first by salary
//	                .thenComparing(e -> e.name));              // then by name
//
//	        // Step 3: Print sorted list
//	        System.out.println("Sorted employees by salary then name:");
//	        for (Employee e : employees) {
//	            System.out.println(e);
//	        }
//	    }
	}


