package array.org;

public class Min_value {
	public static void main(String[] args) {
		int a[]= {10,20,5,9,10};
		int len=a.length;
		System.out.println(len);
		
		
		int min=a[0];
		
		for(int i=0;i<a.length;i++) {
		if(a[i]<min) {
			min=a[i];
		}
		
			
		}
		System.out.println(min);
	}

}
