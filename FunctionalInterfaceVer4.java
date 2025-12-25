// introduced  @functionalinterface
// @functionalinterface // ERROR
//RULE:INTERFACE should contain only one abstract Method can have other Methods
@FunctionalInterface
interface I //RULE:INTERFACE should contain SAM(single Abstract Method)
{
	// can i have multiple abstract methods = Ans: NO 
              void printMessage(); // now only 1 is visible for compiler
	//        void wishMessage();
	default void dMeth1() // In Java 8 introduced as non access midfier 
	             {
		            // can it be empty??
	             }
	static void dMeth2() // In Java 8 introduced as non access midfier 
	             {
		            // can it be empty??
	             }			 
				 
}
class  FunctionalInterfaceVer4
{    
	public static void main(String args[])
	{
		 
	}

}
