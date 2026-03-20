package com.java8DurgeshOld;

import com.java8Durgesh.MyInter;

public class MyInterImpl implements MyInter{
//1 way
	@Override
	public void myMethod() {
		// TODO Auto-generated method stub
		System.out.println("this is the implementation of myimpl");
	}

		
	public static void main(String[] args) {
	//2 way
		//ANonymous class
		MyInter myInter=new MyInter() {

			@Override
			public void myMethod() {
				
				System.out.println("a");
			}
			
		};
		
	}
}
