package com.java.simpleProgr;

public class Largest3Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=10,b=35,c=42;
		
		if(a>=b && a>=c) {
			System.out.println(a);
		}else if(b>=c && b>=a) {
			System.out.println(b);
		}else {
			System.out.println(c);
		}
	}

}
