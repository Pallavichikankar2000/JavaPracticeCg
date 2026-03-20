package com.java8.stringProgram;

import java.util.HashSet;
import java.util.TreeSet;

public class MergeTwArraySort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr1[] = {1,2,2,3,5,5,6};
		
		int arr2[]= {1,2,6,7,8,9};
		
		TreeSet<Integer> set= new TreeSet<Integer>();
		
		for(int num:arr1) {
			set.add(num);
		}
		for(int num:arr2) {
			set.add(num);
		}
		 System.out.println(set);
		
		
	}

}

