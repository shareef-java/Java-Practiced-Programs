interface I
{
	  void show(); // by default abstract,public
	 
}
class C implements I
{
	public  void show() // becomes  public now so it is overriding
	        {
		      System.out.println("Welcome to Java 8 world");
	        }
	 
}
class  DefaultMethodsVer3
{    
	public static void main(String args[])
	{
		C c=new C();
          c.show();	
		 
	}
}