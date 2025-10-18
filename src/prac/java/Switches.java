package prac.java;
import java.util.*;

public class Switches {
	public static void main(String[] args) {
		Switches SW=new Switches();
		//SW.breaks();
		SW.continus();
		//SW.switchs();
		
	}
	
	public void breaks() {
		int a=0;
		while(a<=5) {
			System.out.println(a);
			if(a==5) {
				break;
			}
			a++;
			
		}
			//System.out.println(a);
		}	
	

    public void continus() {
    	int a = 0;
    	while(a<=5) {
    		if(a==5) {
    			a++;
    			continue;
    		}
    		System.out.println(a);
    		a++;
    	}
    	
    }
    public void switchs() {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("enter thr number 1 to 7 in a weeek");
    	int day =sc.nextInt();
    	switch(day) {
    		case 1:
    			System.out.println("Monday");
    			break;
    		case 2:
    			System.out.println("tuesday");
    			break;
    		case 3:
    			System.out.println("wednwsday");
    			break;
    		case 4:
    			System.out.println("thursday");
    			break;
    		case 5:
    			System.out.println("friday");
    			break;
    		case 6:
    			System.out.println("saturday");
    			break;
    		case 7:
    			System.out.println("sunday");
    			break;
    		default:
    			System.out.println("Enter The Valuable Number");
    			
    			
    			
    	}	
    }
    
}

