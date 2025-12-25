 
interface I
{
 
	default  void display1()// from Java 8 allowed
	         {
		       System.out.println("excecuted Interface's default display1() method");  
	         }  
	default  void display2()// from Java 8 allowed
	         {
		       System.out.println("excecuted Interface's default display2() method");  
	         } 		 
}
class  C implements I
{
	// display() inherited  HERE
	
}
class  DefaultMethodsVer5
{    
	public static void main(String args[])
	{
		C c=new C();
		c.display1();
		c.display2();
	}

}
