package com.example.demo.arraysssspr;

public class CheckArraysissortedOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr = {1,26,3,4,5};
		
		for(int i=0;i<arr.length-1;i++) {
			
			if(arr[i]>arr[i + 1]) {//1>2 2>3 3>4 4>5
				
				System.out.println("not sorted");
			return;
			}
		}
		System.out.println("sorted");
	}

}
