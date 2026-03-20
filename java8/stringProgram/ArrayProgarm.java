package com.java8.stringProgram;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ArrayProgarm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		 int[] a= {1,7,5,8,2,3,4,5};
		 
		 int max=a[0];
		 
		 for(int i=1;i<a.length;i++) {
			 
			 if(a[i]>max) {
				 max=a[i];
			 }
			 
		 }
		 System.out.println(max);//5
		 
		 System.out.println("__________________________________________________________________________");
		 
		 
		 int min=a[0];
		 
		 for(int i=1;i<a.length;i++) {
			 if(a[i]<min) {
				 min=a[i];
			 }
		 }
		 System.out.println(min); //1
		 
		 System.out.println("__________________________________________________________________________");
		 
		 for(int i=a.length-1;i>=0;i--) {
			 System.out.println(a[i]);
		 }
		 
		 System.out.println("__________________________________________________________________________");
		 
		 //sort array
		 
		 for(int i=0;i<a.length;i++) {
			 for(int j=i+1;j<a.length;j++) {
				 if(a[i]>a[j]) {
					 int temp=a[i];
					 a[i]=a[j];
					 a[j]=temp;
				 }
			 }
		 }
		 System.out.println(Arrays.toString(a));
		 
		 
		 
		 //duplicate 
		 System.out.println("____________________ duplicate______________________________________________________");
		 
		 
		 for(int i=0;i<a.length;i++) {
			 for(int j=i+1;j<a.length;j++) {
				 if(a[i]==a[j]) {
					 System.out.println(a[j]);//5
				 }
			 }
		 }
			 System.out.println("_________________Remove Duplicate Elements Using Set______________________________________________________");
			
			 
			 
			 Set<Integer> set=new HashSet<>();
			 
			 for(int num:a) {
				 set.add(num);
			 }
			 System.out.println(set);
		 
			 
		 System.out.println("___________sum____________");
		 
		 int sum=0;
		 
		 for(int num:a) {
			 sum=sum+num;
		 }
		System.out.println(sum);
		
		
		System.out.println("-----------even odd_________________");
		
	
	}
	

	
	

}
