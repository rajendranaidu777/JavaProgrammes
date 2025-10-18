package prac.java;
import java.util.*;

public class Arrysprac {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the element size:");
		int size=sc.nextInt();
		int[] numbers=new int[size];
		
		System.out.println("enter the" + size +"elements:");
		
		for(int i=0;i<size;i++) {
		
				
			
			
			numbers[i]=sc.nextInt();
			}	
				//System.out.println("array length is" + numbers.length);
			
		System.out.println("array length is" + numbers.length);
		for (int num:numbers)
		System.out.println("the elemens is "+ num + " ");
		System.out.println("");
		}
		//System.out.println("");
	

}
