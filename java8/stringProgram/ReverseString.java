package com.java8.stringProgram;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         String s="java";
         
         String result= s.chars().mapToObj(c-> String.valueOf((char) c))
          .reduce("",(a,b)-> b + a);
          System.out.println(result);
          
          //initially a is empty  ""
//a-previous result b curreent character
          
          
	}

}
