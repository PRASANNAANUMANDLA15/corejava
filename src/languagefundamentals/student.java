package languagefundamentals;

public class student {
	String name;
	String course;
	int id;
	double marks;
	
	student(String n,String c,int i ,double d){
		name=n;
		course=c;
		id=i;
		marks=d;
		
	}
	void display() {
	System.out.println("name of the:"+name);
	System.out.println("course of the:"+course);
	System.out.println("id of the :"+id);
	
	System.out.println("marks of the:"+marks);}
	
	
	

	public static void main(String[] args) {
	student	s1=new student("prasanna","mca",8,74);
	s1 .display();

	}

}
