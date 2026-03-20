package com.java;

public class Day3Code {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//3) reverse a given string. i/p="Capgemini"
		
		String name="Capgemini";
		
		
		String rev="";
		
		for(int i=name.length()-1;i>=0;i--) {
			
			rev=rev+name.charAt(i);
		}
		System.out.println(rev);
	}

}
