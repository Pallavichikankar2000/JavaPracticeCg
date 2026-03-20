package com.java8Practice;

import java.util.HashSet;

public class Day6ArrayImp {

	public static void main(String[] args) {
	

//		Find maximum and minimum element

		int[] a= {11,22,33,44,55,55};
		
		int max=a[0];//11
		int min=a[0];//11
		
		
		for(int i=1;i<a.length;i++) {
			
			if(a[i] > max) {
				max=a[i];
			}
			
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println(max);//55
		System.out.println(min);//11
		
//		Find second highest number
		 
		int largest=Integer.MIN_VALUE;
		int sec_largest=Integer.MIN_VALUE;
		
	
		for(int i=0;i<a.length;i++) {
			
			if(a[i]>largest) {
				
				sec_largest=largest;
				largest=a[i];
			}
			else if(a[i]>sec_largest && a[i]!=largest) {
				
				sec_largest=a[i];
			}
		}
		System.out.println(sec_largest);
//		Reverse an array

		
		for(int i=a.length-1;i>=0;i--) {
			
			System.out.println(a[i]);
		}
//		Remove duplicates
		 
		HashSet<Integer> set=new HashSet<Integer>();
		
		for(int num:a) {
		if(!set.add(num)) {
			System.out.println("dup" + num);
		}
		}
		
	
//		Find sum and average of elements
		
		       int sum=0;
		       
		       for(int num:a) {
		    	   sum=sum+num;
		       }
		       
		       double avg=sum/a.length;
		       
		       
		       System.out.println("sum" + sum);
		       System.out.println("avg" + avg);
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
		       
	}

}
