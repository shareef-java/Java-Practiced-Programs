// NOTE that all the cases are executed if u input 2 or 0 in this program
import java.util.Scanner;
class Main
{
 public static void main(String[] args) 
 {
	Scanner   scObjRef=new Scanner(System.in); // System.in=keyboard
    System.out.print("Please enter a digit(0-2)?");  // prompting message/question
	         int  n=scObjRef.nextInt();
			 switch(n)
			 {
				case 2:System.out.println("Two");
				       break;  // better use this to execute only one case
				case 0:
        				System.out.print("ZERO");
				        System.out.println(" was given by user");
						// no need of braces in above
					   break;	// better use this to execute only one case
					   //continue; // koushik doubt-> ERROR
				case 1:
				      System.out.println("One");
					  
			   default:  // still this executed: problem
			     System.out.println("You fool , read the question carefully..");
			}
                       //System.out.println("please enter between 0 and 9 only!!!");
 }

}
