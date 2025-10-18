package oops.org;

public class inheritance {
	public static void main(String[] args) {
		 parent_E PE = new  parent_E();
		 PE.sums();
		 PE.mul();
		 PE.display();
		 PE.display1();
		 PE.print();
		
	}
}
	
	 class parent_A{
		 void sums() {
			 int a = 10;
			 int b= 20;
			 System.out.println("Sum of the two nums is:"+ (a+b));
			 System.out.println("Parent A is accessed");
		 }
}
	 
	 class parent_B extends parent_A {
		 void mul() {
			 int a = 30;
			 int b = 30;
			 System.out.println("Mul of the two nums is :" + (a*b));
			 System.out.println("Parent B is accesssed");
		 }
	 }

	 class parent_c extends parent_B {
		 void display() {
			 System.out.println("Parent c is accessed");
		 }
	 }

	 class parent_d extends parent_c {
		 void display1() {
			 System.out.println("parent D is accessed");
		 }
	 }

	 class parent_E extends parent_d {
		 void print() {
			 System.out.println("Parent E is accessed");
		 }
	 }