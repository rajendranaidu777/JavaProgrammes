package Arrays.org;

import java.sql.Array;
import java.util.Arrays;
import java.util.Collections;

public class arris_1d {
	public static void main(String[] args) {
		
		arris_1d arr=new arris_1d();
		//arr.arrs();
		//arr.lenths();
		//arr.sorts();
		//arr.dynamic();
		//arr.sums();
		//arr.reverse();
		//arr.maxm();
		//arr.evod();
	}
	
	
	public void arrs() {
		
		int[] roll = new int[5];
		roll[0] = 10;
		roll[1] = 100;
		roll[2] = 1000;
		roll[3] = 10000;
		roll[4] = 100000;
		
		System.out.println("size of the array:");
			System.out.println(roll.length);
			System.out.println("elemets of the array :");
			System.out.println(Arrays.toString(roll));
		}
		
	
	
	public void lenths() {
		int[] roll = new int[5];
		
		//for(int i=0;i<5;i++) {
			System.out.println(roll.length);
			
		}
	
	
	public void sorts() {
		int[] roll = new int[5];
		roll[0] = 10;
		roll[1] = 1;
		roll[2] = 100;
		roll[3] = 10000;
		roll[4] = 1000;
		
		Arrays.sort(roll);
		System.out.print(Arrays.toString(roll));
		
		System.out.println("\n*******");
		
		for(int i=0;i<5;i++) {
		System.out.println(roll[i]);
		}
		
	}
	
	public void dynamic() {
		int[] robo = {17868764,20085858,3607557,4035,509};
		
		for( int ref:robo ) {
			System.out.println(ref);
			
			}
		//for(int i=0;i<5;i++) {
			//System.out.println(i);
		
	
		System.out.println(Arrays.toString(robo));

			
	}
	
	public void sums() {
		int n[] = {10,15,20,25,30,35,40};
		
		
		int sum= 0;
		
		for(int num:n ) {
			System.out.println(num);
			
			sum+=num;
			
			System.out.println(sum);
			
		}
		//System.out.println();
		
		System.out.println("sum of the elements is:" + sum);
		
		
		
	}
	
	
	public void reverse() {
		
		int[] arr = { 10,20,30,40,500,1000};
		
		//for(int num:arr) {
			
			//System.out.println(num);
		
		
		         for(int i=arr.length-1;i>=0;i--) {
			          // arr[i]=arr.length;
			            System.out.print("  "+arr[i]);
		}
		
		//System.out.println(Arrays.toString(arr));
	}
	
	
	
	
	public void maxm() {
		int[] arr = {10,20,30,40,50};
		
		int max=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		
		System.out.println("Maximum element is:" + max);
	}
	
	
	
	public void evod() {
		int[] arr = {20,30,54,2,8,93};
		int even=0,odd=0;
		
		//Arrays.sort(arr);
		System.out.print(" Even nmbers:");
		for(int num:arr) {
			if(num % 2 == 0)
				System.out.print(num);
			even++;
		}
		
		System.out.println(even);
		
		
		System.out.println(" odd numbers: ");
		for(int num:arr) {
			if(num % 2 != 0) {
				System.out.println(num);
			odd++;	
			}
		}
		
		System.out.println(odd);
		
	
		
		
		
		System.out.println("Even num is:" + even);
		System.out.println("Odd num is :" + odd);
		}
	}
	
	
	


