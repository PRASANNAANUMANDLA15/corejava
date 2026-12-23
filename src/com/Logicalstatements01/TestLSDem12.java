package com.Logicalstatements01;

import java.util.Scanner;

public class TestLSDem12 {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a nymber");
		
		int a = sc.nextInt();
        System.out.println("enter another number");
		int b = sc.nextInt();
		
	     System.out.println("Enter a symbols like + * / % -");
	     String symb=sc.next();
		
		switch(symb) {
			case "+": System.out.println("sum two numbers:"+(a+b));
			
			case "*" :System.out.println("product of two num:"+(a*b));
			case "/" :System.out.println("quficient two numbers:"+(a/b));
			case "%" :System.out.println("reminder two numbers:"+(a%b));
			case "-" :System.out.println("difference two numbers:"+(a-b));
			default:System.out.println("Invalid Symbal to proced!!");
			
		}
		sc.close();
		System.out.println("main method ended");
		
	}

}
