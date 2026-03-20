package com.java8.stringProgram;

import java.util.Arrays;

public class SecLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int[] a= {2,1,2,3,45,1,55,99,100};
        
        int largest=Integer.MIN_VALUE;
        int sec_largest=Integer.MIN_VALUE;
        
        for(int i=0;i<a.length;i++) {
        	
        	if(a[i]>largest) {
        		
        		sec_largest=largest;
        		largest=a[i];
        	}
        	else if(a[i]>sec_largest && a[i] != largest) {
        		sec_largest=a[i];
        	}
        }
        System.out.println(sec_largest);//99
        
        System.out.println("____________duplicate_______");
        
        for(int i=0;i<a.length;i++) {
        	for(int j=i+1;j<a.length;j++) {
        		if(a[i]==a[j]) {
        			System.out.println(a[i]);
        		}
        	}
        }
        
        
        //missing no
        
        int[] b= {1,2,4,5};
        
        int sum=0;
        int no=5;
        
        for(int num:b) {
        	sum=sum+num;
        }
        
        int total=no*(no+1)/2;
        
        System.out.println("missing no + : " + (total-sum));
        
        
//shift zero to end
        
        int[] arr= {1,0,2,0,3};
        
        int count=0;
        
        for(int i=0;i<arr.length;i++) {
        	
        	if(arr[i] != 0) {
        		arr[count++]=arr[i];
        	}
        }
        
        for(int i=count;i<arr.length;i++) {
        	arr[i]=0;
        }
        
    System.out.println(Arrays.toString(arr));    
        
	}

}
