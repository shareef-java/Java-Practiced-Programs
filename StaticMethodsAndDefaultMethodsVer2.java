 
interface I
{
 	default  void defaultDisplay()// from Java 8 allowed
	              {
		           System.out.println("excecuted Interface's default display() method");  
	              } 
	static  void staticDisplay()// from Java 8 allowed
	             {
		          System.out.println("excecuted Interface's static display() method");  
	             } 
							 
}
class  StaticMethodsAndDefaultMethodsVer2
{    
	public static void main(String args[])
	{
		I.staticDisplay(); // uses Interface name to invoke
		I.defaultDisplay();  // can i do the same in this case???
		 
	}

}
