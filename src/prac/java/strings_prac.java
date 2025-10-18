package prac.java;

import java.util.Arrays;

public class strings_prac {
	public static void main (String[] args){
		strings_prac SP = new strings_prac();
		//SP.litstring();
		SP.nonlit();
	}
	
	public void litstring() {
		String a = "Chennai";
		String b = "chennai";
		// used to FOUND the address of the variables
		System.out.println(System.identityHashCode(a));
		System.out.println(System.identityHashCode(b));
		
		a.concat("Hi");
		//System.out.println(a);
		
		 String c=a.concat("Hello");
		 System.out.println(c);
		 System.out.println(a);
		 
		 
			 System.out.println(a==b);
			 System.out.println(a.equals(b));
			 System.out.println(a.equalsIgnoreCase(b));
			 
	}
	
	
	public void nonlit() {
		String a = "selenium";
		String b = "selenium";
		String str = new String();
		
		a.equals(b);
		System.out.println(a.equals(b));
		
		System.out.println(a.length());
		char c = a.charAt(4);
		System.out.println(c);
		
		int length = a.length();
		System.out.println("Total index lenght of the string" + length);
		
		for(int i=0;i<a.length();i++) {
			if(i % 2 == 0) {
				System.out.println(a.charAt(i));
			}
		}
		
		
		System.out.println(a==b);
		System.out.println(a.equals(b));
		System.out.println(a.equalsIgnoreCase(b));
		
		
		
		String up = a.toUpperCase();
		System.out.println(up);
		
		
		String low = a.toLowerCase();
		System.out.println(low);
		
		
		int index= a.indexOf('l');
		System.out.println("index of : " + index);
		
		int lindex = a.lastIndexOf('s');
		System.out.println("lastindex of:" + lindex);
		
		//sub string
		
		String sub = a.substring(a.indexOf('s'),a.lastIndexOf('m')+1);
		System.out.println("substring is:" + sub);
		//split() 
		
		String d = "Selenium testing course";
		
		String[] Sp = d.split(" ");
		System.out.println("split is:"+ Arrays.toString(Sp));
		
		for(int i=0;i<Sp.length;i++) {
			if(Sp[i].equalsIgnoreCase("selenium")) {
				System.out.println("java presents on the index :" + i);
				
			}
						
		}
		
		
		///trim////
		
		String trm = "   Welcome   ";
		System.out.println(trm);
			
		System.out.println(trm.trim());
		
		
		///stats with
		
		boolean sts = d.startsWith("Selenium");
		System.out.println("strts with string is:" + sts);
		
		///endswith
		
		boolean end = d.endsWith("course");
		System.out.println("ends with string is:"+ end);
		
		//blnk ad empty 
		String e = " ";
		boolean blnk=e.isBlank();
		System.out.println(blnk);
		
		boolean empt=e.isEmpty();
		System.out.println(empt);
		
		String num="12345";
		String value=String.valueOf(num);
		
		System.out.println(value);
		
		String n = "Javacore";
		String reverse=" ";
		
		for(int i=n.length()-1;i>0;i--) {
			reverse=reverse + n.charAt(i);
			
			//System.out.println(reverse);
		}
		
		System.out.println(reverse);
				
				
				
		
		
					
	}
	
	
	

}

