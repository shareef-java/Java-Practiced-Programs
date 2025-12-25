interface I
{
	  void show(); // by default abstract,public
	 
}
class C implements I
{
	 void show() // becomes weaker acces (default access is weaker than public)
	 {
		 System.out.println("Welcome to Java 8 world");
	 }
	 
}
class  DefaultMethodsVer1
{    
	public static void main(String args[])
	{
		C c=new C();
          c.show();	
		 
	}
}