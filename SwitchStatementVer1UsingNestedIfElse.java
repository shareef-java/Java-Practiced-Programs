import java.util.Scanner;
class Main
{
 public static void main(String[] args) 
 {
	Scanner   scObjRef=new Scanner(System.in); // System.in=keyboard
    System.out.print("Please enter a digit(0-9)?");  // prompting message/question
	         int  n=scObjRef.nextInt();
			   if(n==0)
				   System.out.println("ZERO");
			   else
				    if (n==1)
						System.out.println("one");
					// complete all the cases upto 9
				
                    else				
                         System.out.println("please enter between 0 and 9 only!!!");
 }

}
