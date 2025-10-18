package returnvalue.org;


public class return_value {
	public static void main(String[] args) {
		return_value RV = new return_value();
		System.out.println("add" + RV.addition());
		System.out.println("sub" + RV.subtraction());
		System.out.println("sub" + RV.multiply());
		
		
		
	}
	
	public  int addition() {
		int a = 10;
		int b= 20;
		int c= a + b;
		//System.out.println(c);
		return c;
		
	}
	
	
	public int subtraction() {
		int a = 10;
		int b = 20;
		int c = a-b;
		return c;
	}
	
	public int multiply() {
		int a = 10;
		int b = 20;
		int c = a*b;
		return c;
		
	}

}
