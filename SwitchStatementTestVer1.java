// NOTE that all the cases has float-type
import java.util.Scanner;
class Main
{
 public static void main(String[] args) 
 {
	Scanner   scObjRef=new Scanner(System.in); // System.in=keyboard
    System.out.print("Please enter a digit(0-2)?");  // prompting message/question
	         float  n=scObjRef.nextFloat();// check with input 1.5????
			 switch(n)// 'n' becomes float type
			 {
				case 2.5:System.out.println("Two");
				       break;  // better use this to execute only one case
				case 0.0:
        				System.out.print("ZERO");
				        System.out.println(" was given by user");
						// no need of braces in above
					   break;	// better use this to execute only one case
					   //continue; // koushik doubt-> ERROR
				case 1.5:
				      System.out.println("One point 5 ");
					  break; // becomes necessary HERE
				default:  // still this executed: problem
			           System.out.println("please enter between 0 and 2 only!!!");
			}
                       
 }

}
