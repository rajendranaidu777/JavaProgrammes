package oops.org;

public class encap_1 {
	public static void main(String[] args) {
		encap_1 ec = new encap_1 ();
		
		ec.add(20,40);
		ec.add(40,100);
		ec.add(100,5000);
		ec.add(200, 390);
		
	}
	
	public void add(int num1,int num2) {
		int sum = num1 + num2;
		System.out.println("sum of the two num is:" + sum);
	}

}
