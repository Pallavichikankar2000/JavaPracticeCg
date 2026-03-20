package com.example.interviewquestion;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//reverse string

		
				  String str1="pallavi chikankar"; //raknakihc ivallap
				  
				  String rev="";
				  
				  for(int i=str1.length()-1;i>=0;i--) {
					  rev=rev+str1.charAt(i);
				  }
		System.out.println(rev);
		
	}

}
