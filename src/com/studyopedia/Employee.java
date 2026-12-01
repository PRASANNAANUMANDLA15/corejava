package com.studyopedia;

public class Employee {
	//class-level variables
	int employee;
	String employeeName;
    String employeeMobileName;
    String employeedepartmentName;
    double baseSalary;
    double totalSalary;
    int age;
    boolean active;
    String gender;
    double bonus;
    // static variable for auto increment
    static int id =1;
    //method to set employee details
    void setDetails(String name, String mobile, 
    		String dept, double salary, int age,
    		boolean active,String gender,double bonus) {

            employeeId = id++;
            employeeName = name;
            mobileNumber = mobile;
            departmentName = dept;
            baseSalary = salary;
            this.age = age;
            this.active = active;
            this.gender = gender;
            this.bonus = bonus;
        }

        // Method to calculate total salary
        void calculateSalary() {
            totalSalary = baseSalary + bonus;
        }

        // Method to print employee details
        void printDetails() {

            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Department: " + departmentName);
            System.out.println("Base Salary: " + baseSalary);
            System.out.println("Total Salary: " + totalSalary);
            System.out.println("Age: " + age);
            System.out.println("Active: " + active);
            System.out.println("Gender: " + gender);
            System.out.println("Bonus: " + bonus);

            System.out.println("----------------------");
        }

        // Method to set 3 employees
        static void setEmployees() {

            Employee e1 = new Employee();
            e1.setDetails("Prasanna", "9876543210",
                    "Java", 25000, 23, true, "Male", 2000);

            Employee e2 = new Employee();
            e2.setDetails("Rahul", "9876543211",
                    "Testing", 30000, 24, true, "Male", 3000);

            Employee e3 = new Employee();
            e3.setDetails("Priya", "9876543212",
                    "HR", 20000, 22, true, "Female", 1500);

            // Calculate salaries
            e1.calculateSalary();
            e2.calculateSalary();
            e3.calculateSalary();

            // Print employee details
            e1.printDetails();
            e2.printDetails();
            e3.printDetails();
        }

        public static void main(String[] args) {

            setEmployees();

        }
    }
    
    
}
