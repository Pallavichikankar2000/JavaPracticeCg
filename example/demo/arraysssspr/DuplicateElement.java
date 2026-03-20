package com.example.demo.arraysssspr;

import java.util.HashSet;

public class DuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {22,11,55,11,33,33};
		
		
		HashSet<Integer> set=new HashSet<Integer>();
		
	for(int num : a) {
		
		if(!set.add(num)) {
			System.out.println(num);
		}
		
	}
	
		
	}

}
