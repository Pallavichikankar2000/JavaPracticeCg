package com.example.demo.loops;

public class SecondLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] arr= {11,22,33,44,55,77};
		
		int largest=Integer.MIN_VALUE;
		int sec_largest=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>largest) {
				
				sec_largest=largest;
				largest=arr[i];
			}
			
			else if(arr[i]> sec_largest && arr[i] != largest) {
				sec_largest=arr[i];
			}
		}
		System.out.println(sec_largest);	
	}

}
