package com.java8Durgesh;

public class A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          System.out.println("exploring");
          
        MyInter myInter = ()->{
        	  System.out.println("My method using lambda");
          };
          
          MyInter myInter1 = ()->{
        	  System.out.println("My method using lambda");
        	  System.out.println("My method using lambda");
        	  System.out.println("My method using lambda");
          };
          myInter.myMethod();
          myInter1.myMethod();
          
          System.out.println("________________________");
          
          Addition addition= (int a,int b,int c)->{
        	  
        	 int sum=a+b+c;
        	  System.out.println("Sum" + sum);
          };
         addition.addition(1, 2, 3);
         
         
	}

}
