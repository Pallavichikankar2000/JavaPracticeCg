package com.java8Durgesh;



public class MethodRefrenceExample {

	public static void main(String[] args) {
		
		
//		Findable findable=()->{
//		System.out.println("find method impl");	
//		};
		//static method reference
		Findable findable=Calculator::doCalculator;
  findable.find();
  
		
	//non static method references
  //1 way
//  Calculator calculatorObject=new Calculator();
//  
//  Findable findable1=calculatorObject::doNonCalculator;
  //2 way
  Findable findable1=new Calculator()::doNonCalculator;
  
  findable1.find();
  
  
  //constructor refer
  Findable findable2=Calculator::new;
  findable2.find();
  
  
  
	}

}
