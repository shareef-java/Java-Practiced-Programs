class Message
{
	// SOLUTION-2: to execute both the methods
	
	 
	 void dispMsg(  )  // NO argument method
	 {
	 	System.out.println("Read Books...");
		// No return statement
	 }
	 
    void dispMsg(int a  ) //  ONE argument method
	 {
		System.out.println("Write Programs in different ways...");
	 
	 }

}
class Polymorphism1MethodOverloadingVer4 
{
	public static void main(String args[])
	{
		 Message msgObj=new  Message();
		         msgObj.dispMsg(4);
				 msgObj.dispMsg( );
	}
}