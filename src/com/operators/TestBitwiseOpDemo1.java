package com.operators;


// & | ^ ~
public class TestBitwiseOpDemo1 {

	public static void main(String[] args) {
		
		System.out.println(true&true);//true
		System.out.println(true&false);//false
		System.out.println(false&true);//false
		System.out.println(false&false);//false
		
		System.out.println(130&30);//2
		System.out.println(60&30);//28
		System.out.println(150&50);//18
		System.out.println(50&20);//16
		
		
		System.out.println("*****************************");
		
		 
		System.out.println(true|true);//true
		System.out.println(true|false);//true
		System.out.println(false|true);//true
		System.out.println(false|false);//false
		
		
		System.out.println(130|30);//158
		System.out.println(60|30);//62
		System.out.println(150|50);//182
		System.out.println(50|20);//54
		
		System.out.println("********************************");
		
		System.out.println(true^true);//false
		System.out.println(true^false);//true
		System.out.println(false^true);//true
		System.out.println(false^false);//false
		
		
		System.out.println(130^30);//156
		System.out.println(60^30);//34
		System.out.println(150^50);//164
		System.out.println(50^20);//34
		
		

	}

}
