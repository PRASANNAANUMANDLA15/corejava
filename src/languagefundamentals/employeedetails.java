package languagefundamentals;

public class employeedetails {
	String name;
	int id;
	double salary;
	String office;
	employeedetails(String n, int i, double s, String o ){
		name=n;
		id=i;
		salary=s;
		office=o;
	}
	//method
	void display() {
		System.out.println("name of the:"+ name);
		System.out.println("id of the:"+id);
		System.out.println("salary of the:"+salary);
		System.out.println("office of the :"+office);
	}

	public static void main(String[] args) {
		employeedetails e1=new employeedetails("prasanna",223,50000,"dell");
		
	
     e1. display();
	}

}
