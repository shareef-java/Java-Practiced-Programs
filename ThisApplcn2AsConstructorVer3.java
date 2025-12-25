class A
{
	 
	    A(int a)
		{
		 System.out.println("Param Constr");
		}
		A() // first entry
		{
			this(36);  // must be in the FIRST LINE
			System.out.println("Def Constructor :Programmer Defined");
			this(8);   // must NOT be in this LINE
		}
}
class ThisApplcn2AsConstructorVer3
{
	public static void main(String args[])
	{
		A aObj=new A(); // def constructor call
		
	}
}