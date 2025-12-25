class Message
{
	// SOLUTION-2: to execute both the methods
	
	 
	 void dispMsg(int a )  // TWO argument method
	 {
	 	System.out.println("Read Books...");
		// No return statement
	 }
	 
     void dispMsg(char x  ) //  ONE argument method
	 {
		System.out.println("Write Programs in different ways...");
	 
	 }
  // Type-2: difference in Type of Arguments
}
class Polymorphism1MethodOverloadingVer4Type2 
{
	public static void main(String args[])
	{
		 Message msgObj=new  Message();
		         msgObj.dispMsg(4 ); // int
				 msgObj.dispMsg('A'); // char
	}
}