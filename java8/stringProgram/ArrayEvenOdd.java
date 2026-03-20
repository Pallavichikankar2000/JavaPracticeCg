package com.java8.stringProgram;

public class ArrayEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {1,2,3,4,5,6};

		int even = 0, odd = 0;

		for(int num : arr){
		    if(num % 2 == 0)
		        even++;
		    else
		        odd++;
		}

		System.out.println("Even: " + even);
		System.out.println("Odd: " + odd);
	}

}
