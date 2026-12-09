package languagefundamentals;

public class mobile {
	String brand;
	int ram;
	double price;
	int year;
	
	mobile(String b, int r, double p, int y){
	brand = b;
	ram=r;
	price=p;
	year=y;
	}
	void display() {
		System.out.println("Brand:"+brand);
		System.out.println("ram:"+ram+"GB");
		System.out.println("price:"+price);
		System.out.println("year:"+year);
	}
    
	public static void main(String[] args) {
	//	method
		
	mobile	m1 = new mobile("iphonepro", 8, 1500000, 2020);
		m1.display();
	}

}
