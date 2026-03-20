package com.java8Practice;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int no=1;
		
		if(no<=1) {
			System.out.println("no is not prime number");
			return; //exit code
		}
		
		boolean isPrime=true;
		
		for(int i=2;i<no;i++) {
			if(no%i==0) {
				isPrime=false;
				break;
				
				
			}
		}
		if(isPrime) {
			System.out.println("No is prime number");
		}
		else {
			System.out.println("No is not prime numbers");
		}
		
	}

}
