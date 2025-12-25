class A
{
	 
	    A(int a)
		{
		   this(); // ofcourse in FIRST LINE
		   System.out.println("Hi");
			
		}
		A()
		{
			this(1); // ofcourse in FIRST LINE
			System.out.println("Bye");
		    
		}
}
class ThisApplcn2AsConstructorVer6
{
	public static void main(String args[])
	{
		A aObj=new A();
	}
}        