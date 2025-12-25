class A
{
	 
	    A(int a)
		{
		   System.out.println("Hi");
			this();
		}
		A()
		{
			System.out.println("Bye");
		    this(1);
		}
}
class ThisApplcn2AsConstructorVer5
{
	public static void main(String args[])
	{
		A aObj=new A();
	}
}