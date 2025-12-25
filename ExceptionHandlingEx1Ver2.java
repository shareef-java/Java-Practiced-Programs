import java.util.Scanner;
class ExceptionHandlingEx1Ver2
{
	public static void main(String args[])
	{
		Scanner scObj=new Scanner(System.in);
		
		System.out.println("input numerator(integer)?");
        int n=scObj.nextInt();
		
		System.out.println("input denominator(integer)?");
        int d=scObj.nextInt();
		
		int q=n/d;
	    
		
		System.out.println("q=" + q);
		System.out.println("welcome");
		System.out.println("Bye Bye");
		
	}
	
}