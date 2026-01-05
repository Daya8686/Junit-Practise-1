package com.JunitPracticeDemo.Practice;

public class Practice {
	
	public String checkFirst2CharatersAreA(String str) {
		if(str.length()<=2) {
			return str.replace("A", "");
		}
		
		String first2Char=str.substring(0,2);
		String remaingChars=str.substring(2);
		return first2Char.replace("A", "")+remaingChars;
	}
	
	public boolean checkFirstAndLastCharsAreSame(String str) {
		if(str.length()<=1) {
			System.out.println("999999999999");
			return false;
		}
		if(str.length()==2) {
			System.out.println("iyxbbhsbsjbsjibsnkscksks");
			return true;
		}
		
		if(str.substring(0, 2).equals(str.substring(str.length()-2))) {
			System.out.println("iiiiiiiiiiiiiiii");
			return true;
		}
		else {
			System.out.println("00000000000000000");
			return false;
		}
	}

}
