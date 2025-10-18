package PracticeSession;

public class linear_search {
	public static void main(String[] args) {
		
		int a[]= {10,20,03,40,50,60};
		int search=500;
		boolean status = false;
		for(int i=0;i<a.length;i++) {
			if(a[i] == search) {
				System.out.println("element to be found "+a[i]);
				status=true;
				break;
			}
			
		}
		
		if(status==false) {
			System.out.println("not found");
		}
	}

}
