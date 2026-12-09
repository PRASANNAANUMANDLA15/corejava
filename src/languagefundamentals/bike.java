package languagefundamentals;

public class bike {
	
	String brand;
	String colour;
	String model;
	double price;
	int year;
	//constructor
	bike(String a,String b,String c, double d,int p){
		brand = a;
		colour= b;
		model = c;
		price= d;
		year=p;
		
				
	}
void display() {
		
		System.out.println("Bike brand:"+ brand);
		System.out.println("Bike colour:"+colour);
		System.out.println("bike model:"+model);
		System.out.println("bike price:"+price);
		System.out.println("bike year:"+year);
}

	//method


	public static void main(String[] args) {
		System.out.println("main method started");
		bike b1 = new bike("Hero honda","black","enfild",1000000,2020);
		bike b2 = new bike("yemaha","white","Royal",6000000,2021);
		b1.display();
		b2.display();
	
		
		



	}

}
