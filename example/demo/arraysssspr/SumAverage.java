package com.example.demo.arraysssspr;

public class SumAverage {

	public static void main(String[] args) {
		
		
		int[] a= {10,20,30,40,50};
		
		int sum=0;
		
		
		for(int num : a) {
			
			sum=sum+num;
		}
		
		double avg=sum/a.length;
		
		System.out.println(sum);
		System.out.println(avg);
	}

}

