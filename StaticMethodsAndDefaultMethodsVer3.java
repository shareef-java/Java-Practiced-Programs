 
interface I
{
 	default  void defaultDisplay()// from Java 8 allowed
	              {
		           System.out.println("excecuted Interface's defaultdisplay() method");  
	              } 
	static  void staticDisplay()// from Java 8 allowed
	             {
		          System.out.println("excecuted Interface's staticdisplay() method");  
	             } 
							 
}
class C implements I
{
	// inherited default method but not static method
}
class  StaticMethodsAndDefaultMethodsVer3
{    
	public static void main(String args[])
	{
		I.staticDisplay(); // uses Interface name to invoke
		//I.defaultDisplay();  // can i do the same in this case???
		// above call problem can be resolved using object only
		C cObj=new C();
		  cObj.defaultDisplay();
	}

}
