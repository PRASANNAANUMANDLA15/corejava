package com.Logicalstatements01;
//200 201 202 203 204
import java.util.Scanner;

public class TestLSDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter status code for more info");
		int statuscode=sc.nextInt();
		
		switch(statuscode){

		case 200 ->System.out.println("ok");
		case 201 ->System.out.println("created");
		case 202->System.out.println("Accpted");
		case 203 ->System.out.println("no content");
		case 204 ->System.out.println("bad request");
		case 205 ->System.out.println("unauthorized");
		case 206->System.out.println("forbidden");
		case 207 ->System.out.println("not found");
		case 208 ->System.out.println("method not Allowed");
		case 209 ->System.out.println("internal server error");
		default->System.out.println("invalid status code in my app");
		}
		
	}

}
