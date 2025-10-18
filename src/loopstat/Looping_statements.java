package loopstat;

public class Looping_statements {
	public static void main(String[] args) {
		Looping_statements LP = new Looping_statements();
		LP.whle();
		//LP.dowhle();
		//LP.dcwhl();
		//LP.dwhile();
	}
	public void whle() {
		int i=10;
		while(i>=100) {
			System.out.println(i);
			i--;
		}
	}
	
	public void dowhle() {
		int i=0;
		do {
			System.out.println("i Love the god");
			i++;
		}
		while(i<=10);
			
		
		
	}
	
	public void dcwhl() {
		 int i = 100;

	        while (i >= 50) {
	            System.out.println(i);
	                
	            i--;
	        }     
     }
	
	public void dwhile() {
		int i = 2;
		 
		 while(i<=20); {
			
			 System.out.print(i);
			 
			 i++;
			 
		 }
				
	}
	
}