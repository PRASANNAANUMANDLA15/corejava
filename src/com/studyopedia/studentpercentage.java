package com.studyopedia;

public class studentpercentage {
	public static void main(String args[]) {
		//Declare variables
		int totalmarks =600;
		int obtainedmarks =480;
		//calculate percetage using type casting
		double percentage = (double)
				obtainedmarks / totalmarks * 100;
		//declare bonus score
		double bonusScore=8.75;
		//convert double into int
		int roundedBonus=(int)bonusScore;
		//print results
		System.out.println("percentage:"+percentage);
		System.out.println("OriginalBonus:"+bonusScore);
		System.out.println("RoundedBonus:"+roundedBonus);
		
	}

}
