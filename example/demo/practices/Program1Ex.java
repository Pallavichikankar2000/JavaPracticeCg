package com.example.demo.practices;


interface Sayable{
	
	void say();
	
}


public class Animal implements Sayable{

	@Override
	public void say() {
	
		System.out.println("this is say");
	}
	
}

public class Program1Ex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
