package com.java8Practice;

import java.util.function.Consumer;

public class StringProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       String name = "tomorrow";
       
       
      String modifiedName= name.replace('o', '3').replace('r', '2');
      
//      System.out.println(name);
   //   System.out.println(modifiedName);)
       
      System.out.println(modifiedName);
      
      
      Consumer<String> print = message -> System.out.println(message);
      print.accept("Hello, Consumer!");
      
      
      String str = "Java Programming";
      
      str=str.toLowerCase();
      
      
      int cosonant=0;
      int vowel=0;
      
      for(char ch:str.toCharArray()) {
    	  
    	  if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ) {
    		  vowel++;
    
    	  }else {
    		  cosonant++;
    	  }
      }
      
      System.out.println("vowel" + vowel);
      System.out.println("cosonant" + cosonant);
      
	}
}




