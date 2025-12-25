class Message
{
	// SOLUTION-2: to execute both the methods
	
	 
	 void dispMsg(int a , double b)  // TWO arguments method
	 {
	 	System.out.println("Read Books...");
		// No return statement
	 }
	 
     void dispMsg( double b,int a ) //  TWO arguments method
	 {
		System.out.println("Write Programs in different ways...");
	 
	 }
  // Type-3: difference in the ORDER of Arguments, if number of args are similar
}
class Polymorphism1MethodOverloadingVer4Type3 
{
	public static void main(String args[])
	{
		 Message msgObj=new  Message();
		         msgObj.dispMsg(4,3.5 );  
				 msgObj.dispMsg(5.6,8);  
	}
}