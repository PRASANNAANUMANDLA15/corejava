package com.Logicalstatements01;

import java.util.Scanner;

public class TestLSDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Are you attending clasess regularly...?");
        boolean AreyouAttendingclassregularly= sc.nextBoolean();
        
        System.out.println("Are you attending practice lab regularly...? ");
        boolean Areyouattendingpracticelabregularly=sc.nextBoolean();
        
        System.out.println("Are you attending mok...?");
        boolean Areyouattendingmok=sc.nextBoolean();
        
        System.out.println("Are you attending the weekley test...?");
        boolean Areyouattendingtheweekleytest=sc.nextBoolean();
        
        System.out.println("Are you really serious about your job....?");
        boolean Areyoureallyseriousaboutyourjob= sc.nextBoolean();
        
        if(AreyouAttendingclassregularly&&Areyouattendingpracticelabregularly&&Areyouattendingmok&&Areyouattendingtheweekleytest&&Areyoureallyseriousaboutyourjob) {
        
        System.out.println("job gurentee!!");
	
        }else {
		System.out.println("you are cheating your parents without mask!!");
	}

}	
}
