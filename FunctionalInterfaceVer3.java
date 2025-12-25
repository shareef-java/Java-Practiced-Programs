// introduced  @functionalinterface
// @functionalinterface // ERROR
@FunctionalInterface
interface I
{
	// can i have multiple abstrcct methos and also default,static methods in Interface???
            void printMessage(); 
	        void wishMessage();
	default void dMeth1() // In Java 8 introduced as non access midfier 
	             {
		            // can it be empty??
	             }
	static void dMeth2() // In Java 8 introduced as non access midfier 
	             {
		            // can it be empty??
	             }			 
				 
}
class  FunctionalInterfaceVer3
{    
	public static void main(String args[])
	{
		 
	}

}
