package com.example.demo.loops;

public class SumAndAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		      int[] arr = {10, 20, 30, 40, 50};

		        int sum = 0;

		        // Calculate sum
		        for (int num : arr) {
		            sum =sum + num;
		        }

		        // Calculate average
		        double average =  sum / arr.length;

		        System.out.println("Sum of array elements: " + sum);
		        System.out.println("Average of array elements: " + average);
		    }
		

	
}
