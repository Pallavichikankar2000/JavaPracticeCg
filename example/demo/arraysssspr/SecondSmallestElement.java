package com.example.demo.arraysssspr;

public class SecondSmallestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] a= {1,3,4,5,5,2,4,99,44};
		
		
		int smallest=Integer.MAX_VALUE;
		
		int sec_smallest=Integer.MAX_VALUE;
		
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]<smallest) {
				sec_smallest=smallest;
				smallest=a[i];
				
			}
			else {
				if(a[i]<sec_smallest & a[i] != sec_smallest) {
					sec_smallest=a[i];
				}
			}
		}
		if(sec_smallest==Integer.MAX_VALUE) {
			System.out.println("is not smalleest");
		}else {
			System.out.println(sec_smallest);
			
		}
		
	}

}
