package PracticeSession;

public class repeatations {
	public static void main(String[] args) {
		
		int a[] = {100,100,200,400,100,100,100};
		int repeat=100;
		int count=0;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]==repeat) {
				count++;
			}
		}
		
		System.out.println("repated count "+count);
	}

}
