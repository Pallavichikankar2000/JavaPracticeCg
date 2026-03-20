package com.java;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CharCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    String str = "java interview";
        Map<Character, Long> result = str.chars()
            .mapToObj(c -> (char) c)
           .filter(Character::isLetterOrDigit)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(result);
        
        
        
        String inputString = "Java Concept Of The Day";

        Map<Character, Long> charCountMap= inputString.chars()
      		  .mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
         System.out.println(charCountMap);
         
         
         String input="pallavi";
         
         Map<Character,Long> r=input.chars().mapToObj(c->(char) c)
        		 .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
         System.out.println(r);
         
         
         
         
         
         
         
         
         
         
         //
         
      
                 String str1 = "java is fun and java is powerful";

                 Map<String, Long> freq = Stream.of(str1.split(" "))
                         .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

                 System.out.println(freq);
                 
                 
                 
                 
                 
                 String str = "java interview questions";
                 String result = "";
                 String[] words = str.split(" ");

                 for (String word : words) {
                     result = result + word.substring(0, 1).toUpperCase() + word.substring(1) + " ";
                 }

                 System.out.println(result.trim());

             }
         

	

}
