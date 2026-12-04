package com.studyopedia;

public class employeesalary {


		    static double getBasicSalary()       { return 50000; }
		    static double getHRA()               { return 20000; }
		    static double getLTA()               { return 5000; }
		    static double mealCoupons()          { return 2200; }
		    static double getPF()                { return 6000; }
		    static double getGratuity()          { return 2400; }
		    static double getSpecialAllowances() { return 3000; }

		    public static void main(String[] args) {
		        System.out.println("main method started !!");

		        double basic    = getBasicSalary();
		        double hra      = getHRA();
		        double lta      = getLTA();
		        double sodexo   = mealCoupons();
		        double pf       = getPF();
		        double gratuity = getGratuity();
		        double sa       = getSpecialAllowances();

		        double totalSalary = basic + hra + lta + sodexo + pf + gratuity + sa;
		        System.out.println("Employee Total Salary is : " + totalSalary);

		        System.out.println("main method ended !!");
		    }
		

	}


