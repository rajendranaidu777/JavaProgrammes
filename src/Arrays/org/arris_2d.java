package Arrays.org;
import java.util.*;

public class arris_2d {
	public static void main(String[] args) {
		arris_2d ar=new arris_2d();
//		ar.nonlit();
	//	ar.litt();
		ar.stud_mark();
		
	
	}
	
	public void nonlit() {
		int[][] data = new int[3][3];
		int rows=data.length;
		System.out.println("Size of the row:"+rows);
		int colums=data[0].length;
		System.out.println("Size of the columns:" + colums);
		
		data[0][0]=10;
		data[0][1]=20;
		data[0][2]=30;
		data[1][0]=30;
		data[1][1]=40;
		data[1][2]=50;
		data[2][0]=60;
		data[2][1]=70;
		data[2][2]=80;
		
		System.out.println("value:"+ data[2][2]);
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<colums;j++) {
				System.out.print(data[i][j]+"   ");
			
		}
		System.out.println();
		}
	}
	
	
	
	public void litt() {
		int[][] arr= {{10,20},{20,40,50},{20,10,30,70}};
		 
		int row = arr.length;
		System.out.println("Size of thr rows:"+ row);
		int colums=arr[1].length;
		System.out.println("Size of the columns"+colums);
		
		//System.out.println(arr[1][2]);
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+"   ");
			}
		
		System.out.println();
		}
	}
	
	
	public void stud_mark() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Eneter the no.of students:");
		int students=sc.nextInt();
		System.out.println("ENter the no.of sub:");
		int subjects=sc.nextInt();
		
		int[][] marks=new int[students][subjects];
	
		
		for(int i=0;i<students;i++) {
			System.out.println("enter the student"+(i+1)+" ");
			for(int j=0;j<subjects;j++) {
				System.out.println("enter the sub"+(j+1)+" ");
			marks[i][j]=sc.nextInt();
				
			}
	System.out.println();
		}
		System.out.println("***Table***");
		System.out.print("Students\t");
		
		for(int j=0;j<subjects;j++) {
			System.out.print("sub"+(j+1)+"\t");
		}
		
		System.out.println();
		
		for(int i=0;i<students;i++) {
			System.out.print("S"+(i+1)+"\t");
			for(int j=0;j<subjects;j++) {
			//	System.out.print("stu  "+(j+1)+"\t");
			
			System.out.print(marks[i][j]+"\t");
		
	}
			System.out.println();

}
		
		System.out.println();
}
}