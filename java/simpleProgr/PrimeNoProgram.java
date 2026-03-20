package com.java.simpleProgr;

public class PrimeNoProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int no=21;

        if(no<=1) {
        	System.out.println("not a prime number");
        	return;
        } 
        boolean isPrime=true;
        
        
        for(int i=2;i<no;i++) {
        	
        	if(no%i==0) {
        		isPrime=false;
        		break;
        	}
        }
        if(isPrime) {
        	System.out.println("prime no");
        }else {
        	System.out.println("no prime no");
        }
	}

}
