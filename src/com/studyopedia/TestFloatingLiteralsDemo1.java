package com.studyopedia;

public class TestFloatingLiteralsDemo1 {
	public static void main(String[] args) {
		float f1 = 10;
		float f2 = 10F;
        
		float f4 = 123.5F;
		float f5 = 0123;
//		float f6 = 0123.5F;
//		float f7 = 0123F;
		float f8 = 0x123;
		float f9 = 0x123F;
//		float f10 = 0x123.5F;//Invalid hex literal number
		
		
		System.out.println(f1);// 10.0
		System.out.println(f2);// 10.0
		System.out.println(f4);//123.5
		System.out.println(f5);
		
	
		System.out.println(f8);
		System.out.println(f9);
//		system.out.println();
		
		
		
		
		
	}

}
