import java.util.Scanner;
class ArraysUsageVer3
{
  public static void main(String[] args)  
  {

	int[] arr=new int[3]; //DECLARATION is compulsory for input values thru Scanner 
	Scanner scObj=new Scanner(System.in);
	//System.out.println("Enter 3 integers:-");
	for(int i=0; i<=2;i++)
	{
		System.out.println("enter an integer?");
	    arr[0] = scObj.nextInt();
	}
	
	for(int i:arr) // only used to fetch/get values form array (not to input)
      System.out.println(i);
		
  }
}