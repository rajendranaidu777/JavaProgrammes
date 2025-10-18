package array.org;
import java.util.*;

public class arrisfunc {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//System.out.println("enter thr rows and columns:");
		System.out.println("enter the no.of students:");
		int students =sc.nextInt();
		System.out.println("enter the subjects:");
		int sub= sc.nextInt();
		//arrays ctreating
		int[][] marks=new int[students][sub];
		//inpt of the sub&marks
		for(int i=0;i<students;i++) {
			System.out.println("Enter the marks for student"+(i+1)+":");
			for(int j=0;j<sub;j++) {
				System.out.println("Subject"+(j+1)+":");
	        marks[i][j]=sc.nextInt();
			}
		   // System.out.println(marks[i][j] + " ");
		}
		
		//System.out.println();
		System.out.println("-----Students marks Table-----");
		System.out.print("students\t");
		
		for(int j=0;j<sub;j++) {
			System.out.print("sub" + (j+1) + "\t");
		}
		System.out.println();
		
		
		for(int i=0;i<students;i++) {
			System.out.print("S" +(i+1)+ "\t");
			for(int j=0;j<sub;j++){
				System.out.print(marks[i][j] + "\t");
					
			}
		
			System.out.println();
		}
	
		
	}

}
