package com.example.demo.string;

public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	String input="aabbccdffe";
	
	   StringBuilder output=new StringBuilder();
	   
	    for(int i=0;i<input.length();i++) {
	    	
	    	char ch=input.charAt(i);
	    	
	    	
	    	if(input.indexOf(ch)==input.lastIndexOf(ch)) {
	    		
	    		output.append(ch);
	    	}
	    }
	    
	    System.out.println(output);//de
	   
	}

}
