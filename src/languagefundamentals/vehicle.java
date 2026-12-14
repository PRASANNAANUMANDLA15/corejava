package languagefundamentals;

public class vehicle {
	String brand;
	String model;
	double price;
	
	
	public vehicle(String brand, String model,double price) {
		super();
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
		
	void display() {
		System.out.println("brand of the:"+brand);
        System.out.println("ram of the:"+model);
        System.out.println("price of the:"+price);
	}
		
		vehicle(){
		System.out.println("no org constructor called from vehicle!!");
		}

	public static void main(String[] args) {
		System.out.println("main method started from vehicle");
		
		System.out.println("main method ended from vehicle");
		
			
		}
}
	
	
    class Scooty extends vehicle{
    	Scooty(){
    		super("Honda", "Active",1500000.00);
    	
    		System.out.println("no org constructor called from scooty!!");
    	}
	public static void main(String[] args) {
		System.out.println("main method started from scooty");
		
		Scooty s1= new Scooty();
		s1.display();
		
		System.out.println("main method ended from scooty");
	}
  
	
    }
			
			
			
			
		
	
		

	


