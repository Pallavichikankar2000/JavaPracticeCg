package com.example.demo.string;

public class UniqueCharacter {

	public static void main(String[] args) {
		
		String input = "AAPBBCCDDE";

		StringBuilder output=new StringBuilder();  //more efficeint for appending 
		//we use to store output
		
		for(int i=0;i<input.length();i++) {
			
			char ch=input.charAt(i);
			System.out.println(ch);
			if(input.indexOf(ch)==input.lastIndexOf(ch)) {
				
				output.append(ch);
				
			}
		}	
		
		System.out.println("Unique characters :" + output);
		
             
}
}