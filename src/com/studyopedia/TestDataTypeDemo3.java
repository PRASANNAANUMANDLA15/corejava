package com.studyopedia;
class student1 {
	int id;
	String name;
	int age;
	Address address;
}
class Address {
	int flot;
	String Plot;
	String street;
	String city;
	String state;
	String pincode;
}
//Driver class
public class TestDataTypeDemo3 {
	public static void main(String[] args) {
		System.out.println("main method started");
		Student s1 = new Student();
   
	    s1.name = "prasanna";
		s1.age = 22;
		s1.address = new Address();
		
		s1.address.flot = 123;
		s1.address.plot = "LID";
		s1.address.street = "kukatpally";
		s1.address.city = "hydrabad";
		s1.address.state = "TG";
		s1.address.pincode = 500009;
		
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.age);
		System.out.println(s1.address);
		
		System.out.println(s1.address.flot);
		System.out.println(s1.address.plot);
		System.out.println(s1.address.street);
		System.out.println(s1.address.city);
		System.out.println(s1.address.state);
		System.out.println(s1.address.pincode);
		
		
	}

}
