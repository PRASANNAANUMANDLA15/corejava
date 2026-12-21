package com.Logicalstatements01;

import java.util.Scanner;
public class TestLSDemo09 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("main method started");
		int year=2026;
		
		if(year%400==0) {
		System.out.println("2026 year is leap");
		}
		else {
			System.out.println("2026 year is not leap");
		}
		
		System.out.println("main method ended");
	}

}
