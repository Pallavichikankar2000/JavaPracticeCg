package com.java;

import java.util.HashSet;

public class DuplicateElementArray {

	public static void main(String[] args) {
		
		
		
		  
		        int[] arr = {1, 2, 3, 2, 4, 5, 1};
		        HashSet<Integer> set = new HashSet<>();
		        System.out.println("Duplicate elements are:");
		        for (int num : arr) {
		            // If element is already in set, it's a duplicate
		            if (!set.add(num)) {
		                System.out.println(num);
		            }
		        }
		   

	}

}


