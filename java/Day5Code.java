package com.java;

public class Day5Code {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		5) Write a program to get the occurrence of a specific letter in a given String.
//	   i/p="Hello"
//	   i/p=l
//	   o/p=2 
////
		String input="Hello";
		char ch='l';
		int count=0;
		
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)==ch) {
				count++;
			}
		}
		System.out.println("");
        System.out.println("Occurrence of '" + ch + "' is: " + count);
		
		
		
		
		
		
	}

}
