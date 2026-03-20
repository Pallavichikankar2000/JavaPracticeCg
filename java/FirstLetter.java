package com.java;

public class FirstLetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "java interview questions";
		
		String result="";
				
		
		String[] words=str.split(" ");
		
		for(String word : words) {
			
			result=result + word.substring(0, 1).toUpperCase() + word.substring(1) + " ";
		}
System.out.println(result.trim());
	}

}

