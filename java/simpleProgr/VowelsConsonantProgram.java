package com.java.simpleProgr;

public class VowelsConsonantProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="pallavi";

str=str.toLowerCase();

int vowel=0;
int cosonant=0;

for(int i=0;i<str.length();i++) {
	       char ch= str.charAt(i);
	       
	       if(ch>='a' && ch<='z') {
	    	   
	    	   if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='e') {
	    		   vowel++;
	    	   }
	    	   else {
	    		   cosonant++;
	    	   }
	       }
}
System.out.println(cosonant);
System.out.println(vowel);
	}

}
