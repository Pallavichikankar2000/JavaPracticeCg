package com.java8Practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day4practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str="pallavi";
		
		String rev="";
		
		
		 for(int i=str.length()-1;i>=0;i--) {
			 
			 rev=rev+str.charAt(i);
		 }
		 System.out.println(rev);
	
//""
	
	//sorted array
	
	
	int[] a= {22,33,78,33,45,1};
	
	for(int i=0;i<a.length;i++) {
		for(int j=i+1;j<a.length;j++) {
			if(a[i]>a[j] ){
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
		}
		}
	}
	System.out.println("sorted array");
	for(int num: a) {
		System.out.println( num + " ");
	}
	
	//
	
//	1️⃣ Filter Out Even Numbers and Sum Odd Numbers
	
    List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
    
   int count= list.stream().filter(e -> e%2 != 0).mapToInt(e->e).sum();
    
    System.out.println(count);//9
    
    //Find Department with Most Employees
    //Find 3rd Highest Salary
    List<Integer> salaries = Arrays.asList(3000, 5000, 7000, 2000, 6000);
    
    
         int thirdS= salaries.stream().sorted(Comparator.reverseOrder()).distinct().
  
          skip(2).findFirst().get();
    
   System.out.println(thirdS); //5000
    
   //Find Department with Most Employees
    
    
   List<String> departments = Arrays.asList("IT", "HR", "IT", "Finance", "HR", "IT");

   String topDept = departments.stream().collect(Collectors.groupingBy(e->e,Collectors.counting()))
		   .entrySet().stream()//👉 Now we want to find which entry (key-value pair) has the highest value.
		   .max(Map.Entry.comparingByValue())//It finds the entry with the largest count (value).
		   .get().getKey();//6️⃣ Get the department name only:
   
   System.out.println("Department with most employees: " + topDept);

		   
    
    //
   int[] a1 = {10, 20, 4, 45, 99};
   
   
   int largest=Integer.MIN_VALUE;
   int sec_largest=Integer.MIN_VALUE;
   
   
   
   for(int i=0;i<a1.length;i++) {
	   
	   
	   if(a1[i]>largest) {
		   
		   
		   sec_largest=largest;
		   largest=a1[i];
	   }
	   else if(a1[i]>sec_largest && a1[i] != largest)
	   {
		    sec_largest=a1[i];
		   
	   }
   }
    System.out.println(sec_largest);
	

}
}
