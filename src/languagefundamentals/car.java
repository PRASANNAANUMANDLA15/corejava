package languagefundamentals;

public class car {
	
	car(String brand, String model, String colour,double price,int year){
	
    this .brand = brand;
    this.model= model;
    this.colour=colour;
    this.price=price;
    this.year=year;
	}
	
	car(String b){
		System.out.println("one arg constuctor called !!");
	    brand = b;
	}
	
	car(){
		System.out.println("no arg constructor called");
		brand ="unknown";
		model ="unknown";
		colour="unknown";
		price=2000000.00;
		year=2026;
	}
	
	
	String brand;
	String model;
	String colour;
	double price;
	int year;

	public static void main(String[] args) {
		System.out.println("main method started");
		car c = new car();
		c.carInfo();
		
		car c1 = new car("skoda");
		c.carInfo();
		car c2 = new car("Victoris","Suziki","Black",2000000.00,2026);
		c.carInfo();
		System.out.println("main method ended");
	}
	
	void carInfo() {
		
		
		System.out.println ("Brand of the car:"+ brand);
		System.out.println("model of the car:"+ model);
		System.out.println("colour of the car:"+ colour);
		System.out.println("price of the car:"+price);
		System.out.println("year of the car:"+year);
		System.out.println("********************************");
	


	}

}
