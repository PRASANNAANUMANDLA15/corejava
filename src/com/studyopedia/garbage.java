package com.studyopedia;

public class garbage {
	public static void main(String[] args) {
		//First object
		garbage obj1 = new garbage();
		//making object eligible by assigning null
		obj1= null;
		//second object
		garbage obj2 = new garbage();
		//Reassining reference
		obj2 = new garbage();
		//Request garbage collection
		System.gc();
		System.out.println("garbage program");
		
		
		
	}

}
