package com.java8Durgesh;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.java8Practice.ForEach;

public class ThreadExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		we can put directly in constructor with the help of lambda
//		()->{
//		System.out.println("new thread");	
//		};
//		
	     Thread thread=new Thread(
	    		 ()->{
    				System.out.println("new thread");	    			
    				}
	    				
	    		 );
	     
	     List<String> l1=new ArrayList<>();
	     l1.add("pallavi");
	     l1.add("rohan");
	     
	     Consumer<String> consumer=(String x)->{
	    	 System.out.println(x);
	     };
	    		 
	     l1.forEach(consumer);
	     
	     System.out.println("_________________");
	     
	     // new way
	     l1.forEach((String x)->{
	    	 System.out.println(x);
	     });
	     
	     
	}

}
