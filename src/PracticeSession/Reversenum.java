package PracticeSession;

public class Reversenum {
   public static void main(String[] args) {
	   
	   int num = 12234;
	   int res=0;
	   
	   while(num > 0) {
		   int dig = num % 10;
		   res = res * 10 + dig;
		   num = num/10;
	   }
	   
	   System.out.println(res);            	 
             }
}
