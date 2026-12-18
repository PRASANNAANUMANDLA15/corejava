package com.operators;

//++  --  +  -

public class unaryOpDemo1 {

	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		
		
		
		System.out.println(++a);//pre increment
		System.out.println(a--);//post decrement
		System.out.println(a++);//post increment
		System.out.println(--a);//pre decrement
		System.out.println(++b);//pre increment
		System.out.println(--b);//pre decrement
		System.out.println(b++);//post increment
		System.out.println(b--);//post decrement
		
		System.out.println(a+b);
		
		
		System.out.println("A value in :"+a);
		System.out.println("B value in :"+b);
		
		

	}

}
