 
interface I
{
 
	default  void display()// from Java 8 allowed
	         {
		       System.out.println("excecuted Interface's default display() method");  
	         }       
}
class  C implements I
{
	// display() inherited  HERE
	
}
class  DefaultMethodsVer4
{    
	public static void main(String args[])
	{
		C c=new C();
		c.display();
	}

}
