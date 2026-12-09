package languagefundamentals;

public class laptop {
	String brand;
	int ram;
	double price;
	laptop(String b,int r,double p){
		brand=b;
		ram=r;
		price=p;
	}
	
		void display(){
			System.out.println("brand of the:"+ brand);
			System.out.println("ram of the:"+ram);
			System.out.println("price of the:"+price);
		}
		
	

	public static void main(String[] args) {
		laptop l1=new laptop("acer",512,50000);
		l1.display();
	}

}
