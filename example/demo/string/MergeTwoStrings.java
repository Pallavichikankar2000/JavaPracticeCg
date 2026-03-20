package com.example.demo.string;

public class MergeTwoStrings {

	public static void main(String[] args) {
		
		
		      String str1 = "I love java";
		        String str2 = "I love python";

		        String merged = str1 + str2;
		        StringBuilder result = new StringBuilder();

		        for (int i = 0; i < merged.length(); i++) {
		            char ch = merged.charAt(i);
		            if (result.indexOf(String.valueOf(ch)) == -1) {
		                result.append(ch);
		            }
		        }

		        System.out.println("Merged string without duplicates: " + result);
		    


	}

}
