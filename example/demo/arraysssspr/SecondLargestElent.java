package com.example.demo.arraysssspr;

public class SecondLargestElent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] a1= {22,11,55,1,200,99};
		
		int largest=Integer.MIN_VALUE;
		
		int sec_largest=Integer.MIN_VALUE;
		
		 for(int i=0;i<a1.length;i++) {
			 
			 if(a1[i]>largest) {
				 sec_largest=largest;
				 largest=a1[i];
			 }
			 else if(a1[i]>sec_largest & a1[i]!=largest) {
				 sec_largest=a1[i];
			 }
		 }
		 if(sec_largest == Integer.MIN_VALUE) {
			 System.out.println("it is not second largesrt");
		 }
		 else {
			 System.out.println(sec_largest);
		 }
	
				
	}

}
