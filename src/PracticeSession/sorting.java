package PracticeSession;

import java.util.Arrays;

public class sorting {
	public static void main(String[] args) {
		
		int a[] = {10,80,50,1,0,100,900,100000};
		
		System.out.println("before sort"+ Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("after sort"+Arrays.toString(a));
	}

}
