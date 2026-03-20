package com.java.simpleProgr;

public class PalindromNumberProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int no=121;
 
 int rev=0;
 
 int temp=no;
 
 while(no!=0) {
	 int digit=no%10;
	            rev= rev*10+digit;
	            no=no/10;
	            
 }
 if(temp==rev) {
	 System.out.println("palindrome no");
 }else {
	 System.out.println("not palindrome no");
 }
	}

}
