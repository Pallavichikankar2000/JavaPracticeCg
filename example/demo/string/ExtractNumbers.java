package com.example.demo.string;

public class ExtractNumbers {

	public static void main(String[] args) {
		
		
		
		   String input = "String1283$";

		   
		 String digitonly=  input.replaceAll("[^0-9]", "");
		 
		 System.out.println(digitonly);//123

	}

}
