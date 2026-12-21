package com.Logicalstatements01;

import java.util.Scanner;
public class TestLSDemo10 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("main method started");
		
		int year=2020;
		
		if(year%400==0){
			System.out.println("2020 year is leap");
		}
			else {
				System.out.println("2020 year is not leap");
			}
		
		System.out.println("main method ended");
	}

}
