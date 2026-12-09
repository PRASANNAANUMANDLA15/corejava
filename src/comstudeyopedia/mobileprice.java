package comstudeyopedia;

public class mobileprice {

	public static void main(String[] args) {
		System.out.println("main method started");
		
	    int price = 15000;
	    System.out.println("Enter mobilephone price:" + price);
	
		
		long Bankbalance = 5000000000L;
		System.out.println("Enter bank balance:" + Bankbalance);
		
    	
	    Float gstpercent = 18.5F;
	    System.out.println("Enter gstpercent:" + gstpercent);
	    
        
	    Double discountpercent = 12.5;
	    	System.out.println("Enter discountpercent:" + discountpercent );
	    	
	    
	    double gstAmount =   gstpercent / 100;
	    	System.out.println("Enter gstpercent:" + gstpercent);
	    	
	    
	    double discountAmount =  discountpercent /100;
	    	System.out.println("Enter disccountAmount:" + discountAmount);
	   
	    
	    
	    double finalprice =  discountAmount + gstAmount;
	    	System.out.println("Enter final payble:" + finalprice);
	   
	    	System.out.println("main method endead");
	}
}

	    
		

	

	  
