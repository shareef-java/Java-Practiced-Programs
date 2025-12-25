class A
{
		
	    A(int a)
		{
			System.out.println("Param constr");
		}
		A()
		{
			System.out.println("Def Constructor: Programmer defined");
		}
}
class ThisApplcn2AsConstructorVer1
{
	public static void main(String args[])
	{
		A aObj1=new A(1); //  calling Param  constr
		A aObj2=new A();  //  calling default constr
	}
}