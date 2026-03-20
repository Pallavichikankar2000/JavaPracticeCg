package com.java.simpleProgr;

public class RevNumberProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int no=12345;
       
       int rev=0;
       
       while(no!=0) {
    	   int digit=no%10; //5
    	   rev=rev*10 + digit;
    	   no=no/10;
    	   
       }
       System.out.println(rev);
	}

}
