package prac.java;

import java.util.Scanner;

public class practise {
	public void if_elses() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the n number");
		int n=sc.nextInt();
		System.out.println("Enter the i number");		
		int i =sc.nextInt();
		
		if(i>=n) {
			System.out.println("yes");
		}
		
		else {
			System.out.println("no");
		}
	}
	
	
	public void else_ifs() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the n number");
		int marks=sc.nextInt();
		
		if (marks>90) {
			System.out.println("Grade A");
			
		}
		
		else if(marks>=80) {
			System.out.println("Grade B");
		}
		else if(marks>=60) {
			System.out.println("Grade c");
		}
		else
			System.out.println("AS per jntu rules");
		
	}
	
	public void nestif() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter The Nation:");
		String Nation =sc.nextLine();
		System.out.println("Enter The Age:");
		int Age=sc.nextInt();
		
		
		if(Nation.equalsIgnoreCase("India")) {
			if(Age>=18) {
				System.out.println("You are eligible for voting");
			}
		}
		
		else {
		System.out.println("not an Indian");
			}
	}
		
		
  
			
		
}
