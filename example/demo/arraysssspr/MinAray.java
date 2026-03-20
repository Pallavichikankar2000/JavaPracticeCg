package com.example.demo.arraysssspr;

public class MinAray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

				
				int[] a1= {22,11,55,1};
				
				int min=a1[0];
				
				int max=a1[0];
				
				 for(int i=0;i<a1.length;i++) {//strt from 1
					 
					 if(a1[i]>max) {
						 max=a1[i];
					 }
					 else if(a1[i]<min) {
						 min=a1[i];
					 }
				 }
				 System.out.println(min);
				 System.out.println(max);
						
			

		}

	}


