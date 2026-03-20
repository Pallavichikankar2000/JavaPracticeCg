package com.example.demo.loops;

public class DuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          int[] arr= {1,2,1,2,3,4,5,5};
          
          for(int i=0;i<arr.length-1;i++) {
        	  for(int j=i+1;j<arr.length;j++) {
        		  
        		  if(arr[i]==arr[j]) {
        			  System.out.println(arr[i]);
        		  }
        	  }
          }
	}

}
