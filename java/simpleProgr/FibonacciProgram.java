package com.java.simpleProgr;

public class FibonacciProgram {

	public static void main(String[] args) {
		
		int no=7;
		int a=0;int b=1;
		
		System.out.println(a + " " + b);

		for(int i=2;i<no;i++) {
			int c=a+b;	
			
			System.out.println(c);
			
			a=b;
			b=c;
		}
	
		
		
	}

}
