package PracticeSession;

public class TwoDArray {
	public static void main(String[] args) {
		int arr[][] = {{10,20},{30,40},{90,100}};
		
		System.out.println("row "+arr.length);
		System.out.println("col "+arr[0].length);
		
		int row=arr.length;
		int col=arr[0].length;
		
		for(int i=0;i<row;i++){
			for(int j=0;j<col;j++) {
				
				System.out.print(arr[i][j]+" ");
			}
	     System.out.println();
		}
				
	}

}
