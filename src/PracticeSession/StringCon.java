package PracticeSession;

import java.util.Arrays;

public class StringCon {
	public static void main(String[] args) {
		String str="Selenium testing";
		System.out.println(str.length());
		
	   System.out.println(str.concat(" java"));
	   System.out.println(str);
	   System.out.println(str.charAt(5));
	   System.out.println(str.replace("testing", "automation testing"));
	   
	   System.out.println(str.substring(0,16));
	   
	   String s ="abc@xyz @gmail.com";
	   String a[] = s.split("@");
	   System.out.println(Arrays.toString(a));
	   
	   
	}

}
