class A
{
	 
	    A(int a)
		{
		  System.out.println("Param Constr");
		}
		A()
		{
			System.out.println("Def Constructor : Programmer Defined");
		}
}
class ThisApplcn2AsConstructorVer4
{
	public static void main(String args[])
	{
		//this(1); // this LINE must be inside constructor
		A aObj=new A();
		//this(2);  // called after creating an object??? what happens??
		  // in above 2 ERRORS: 1) not in 1st LINE 2) not insode constructor

		//aObj.this(); // can not write HERE
	}
}