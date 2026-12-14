package languagefundamentals;

public class product {
	String productname;
	double price; 
	
	//parameterized constructor
	
	    product(String productname, double price){
		this.productname=productname;
		this.price=price;
	}
	    //Display method
	void display() {
		System.out.println("product name:"+productname);
		System.out.println("product price:"+price);
	}
	
	
	

	public static void main(String[] args) {
		product p1=new product("tv",5000.00);
		product p2 = new product("laptop",30000.00);
		p1.display();
		p2.display();

	}

}
