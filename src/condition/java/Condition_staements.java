package condition.java;

public class Condition_staements {
	public void if_condition() {
		int marks=15;
		if(marks>=35) {
			System.out.println("student pass");
		}
		else {
			System.out.println("fail");
		
		}
				
		
	}
	public void else_if() {
		int marks=75;
		
		if(marks>=90) {
			System.out.println("Grade A");
		}
		
		else if(marks>=80) {
			System.out.println("Grade B");
		}
		
		else if(marks>=65) {
			System.out.println("Grade c");
		}
		
		else if(marks>=45) {
			System.out.println("Grade D");
		}
		else {
			System.out.println("re attemt");
		}
			
	}
	
	public void nested_if() {
		int age=24;
		String nationality="india";
		
		if(nationality=="india") {
			if(age>=18) {
				System.out.println("eligible for Vote");
			}
		}
	}
	

public static void main(String[] args)	{
	Condition_staements cs=new Condition_staements();
	cs.if_condition();
	cs.else_if();
	cs.nested_if();
}

}



