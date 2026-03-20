package com.java8Practice;

public class Day7StringImpAdvanced {

	public static void main(String[] args) {
	

//		Reverse a string
     String input="pallavi";
     String rev="";
     
     for(int i=input.length()-1;i>=0;i--) {
    	 rev=rev+input.charAt(i);
     }
System.out.println(rev);    		 
    		 
     
		
//		Check if a string is palindrome
             
if(input.equals(rev)) {
	System.out.println("palindrome no");
}
else {
	System.out.println("not palindrome no");
}
//		Count vowels and consonants in a string
       
String str="sweet";
              str=str.toLowerCase();
              int vowel=0;
              int consont=0;
              for(char ch:str.toCharArray()){
            	  if(ch>='a' && ch<='z') {
            	  if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
            		  vowel++;
            	  }
            	  else {
            		  consont++;
            	  }
            	  }
              }
              System.out.println(vowel);//2
              System.out.println(consont);//3
//		Find frequency of each character
//
//		Remove duplicate characters
//
//		💡 Tip: Use toCharArray(), StringBuilder.reverse(), and Java 8 Collectors.groupingBy() for counting.
	}

}
