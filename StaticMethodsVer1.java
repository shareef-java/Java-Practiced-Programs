 
interface I
{
 	static  void display()// from Java 8 allowed
	             {
		          System.out.println("excecuted Interface's static display() method");  
	             } 		 
}
class  C implements I
{
	// display() NOT inherited  HERE bcz it is an interface static method
	
}
class  StaticMethodsVer1
{    
	public static void main(String args[])
	{
		C c=new C();
		  c.display();
		 
	}

}
