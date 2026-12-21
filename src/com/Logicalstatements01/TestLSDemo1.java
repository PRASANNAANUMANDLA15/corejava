package com.Logicalstatements01;

import java.util.Scanner;
public class TestLSDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		
		if(age >18) {//21
			System.out.println("Congratulation");
			System.out.println("your  eligible for voting");
		}
		else {
			System.out.println("you have time");
			System.out.println("Better luck next time");
			
		}
		System.out.println("main method endaed");
		
	}

}
