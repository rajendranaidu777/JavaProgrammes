package prac.java;

public class Publicovermainm {
	void add() {
		System.out.println("method 1");
	}
	
	void add(String a) {
		System.out.println(a);
		
	}
	
	void add (int a,String b) {
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		Publicovermainm pm = new Publicovermainm();
		pm.add();
	}

}
