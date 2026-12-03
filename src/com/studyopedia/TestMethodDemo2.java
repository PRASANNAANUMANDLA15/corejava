package com.studyopedia;
//No return type + with Parameters
public class TestMethodDemo2 {

	public static void main(String[] args) {
		System.out.println("main method startrd");
	    addition(10,20,30);
		subtraction(500,50);
		division(100,2);
		subtraction(200,5);
		module(55,6);
		System.out.println("main method ended");
	}
	//Whenever the method is with parameters, the method must called by argument.
	static void addition(int a, int b, int c) {
		System.out.println("addition method called");
		System.out.println("Addition of three numbers:"+a +b +c);
		
	}
	static void subtraction(int a, int b) {
	
		System.out.println("Subtraction method called");
//      The operator - is undefined for argument type(s) String , int
		
//		System.out.println("subtraction of two numbers:" + a - b);
		System.out.println("subtraction of two numbers:" +( a - b));
		
	}
	static void division(int a, int b) {
		System.out.println("division method called");
		System.out.println("division of two numbers:"+( a / b));
	}
	static void multiplication(int a, int b) {
		System.out.println("multiplication method called");
		System.out.println( "multiplication of two number:"+(a * b));
	}
	static void module(int a, int b) {
		System.out.println("module method called");
		System.out.println("module of two number:"+(a % b));
		
	
	

	}

}
