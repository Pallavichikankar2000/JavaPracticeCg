package com.java;

import java.util.Arrays;

public class Day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//2) print the 3rd highest from array.
		
	
		        int[] arr = {10, 20, 4, 45, 99, 6};

		        
		        Arrays.sort(arr);
		        
		        int thirdhighest = arr[arr.length-3];
		        
		     
				System.out.println(thirdhighest);
				
				
		        
		        int first = Integer.MIN_VALUE;
		        int second = Integer.MIN_VALUE;
		        int third = Integer.MIN_VALUE;

		        for (int num : arr) {
		            if (num > first) {
		                third = second;
		                second = first;
		                first = num;
		            } else if (num > second && num != first) {
		                third = second;
		                second = num;
		            } else if (num > third && num != second && num != first) {
		                third = num;
		            }
		        }

		        System.out.println("3rd highest number is: " + third);
		    }
	
	

}
