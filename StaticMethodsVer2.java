 
interface I
{
 	static  void display()// from Java 8 allowed
	             {
		          System.out.println("excecuted Interface's static display() method");  
	             } 		 
}
class  StaticMethodsVer2
{    
	public static void main(String args[])
	{
		 
		  I.display(); // calling thru an 'interfaceName' Like a ClassName
		 
	}

}
