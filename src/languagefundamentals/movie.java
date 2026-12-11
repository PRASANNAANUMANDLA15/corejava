package languagefundamentals;

//copy constructor:copying object
public class movie {
	String director;
	String hero;
	String heroin;
	String name;
	double budget;
	
	movie() {
		System.out.println("Default constructor");
		
	}
	
	
	public movie(String director, String hero, String heroin, String name, double budget) {
		
		
		

		this.director=director;
		this.hero=hero;
		this.heroin=heroin;
		this.name=name;
		this.budget=budget;
	}
			
	
	void display() {
		System.out.println(director);
		System.out.println(hero);
		System.out.println(heroin);
		System.out.println(name);
		System.out.println(budget);
	}
		

	public static void main(String[] args) {

	    movie m1= new movie("rajamauli","maheshbabu","priyanka chopra","varanasi",500000000.00);
	    m1.display();
	    
	    movie m2 = new movie("rajamauli","maheshbabu","priyanka chopra","varanasi",500000000.00);
	    m2.display();
	}
		
	
		

	}


