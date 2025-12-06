import java.util.*;

public class Functions {
    public static int printAverage(int a,int b,int c){
        System.out.println("Your Average Of 3 Number is: ");
        int  avg = (a + b + c) / 3; //calculate average
        return avg;
    }
    
	public static  void main (String[] args) {
	    //input from user
	    Scanner sc = new Scanner(System.in);
	    
		System.out.println("Enter The Value Of a:");
		int a = sc.nextInt();
		
		System.out.println("Enter The Value Of b:");
		int b = sc.nextInt();
		
		System.out.println("Enter The Value Of c:");
		int c = sc.nextInt();
		
		int avg = printAverage(a,b,c);
		
		System.out.println(avg); //calling function
	}
}