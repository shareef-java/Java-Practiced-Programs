class A
{
		
	    A(int a) // first entry
		{
			       //A(); // Prog can not call constructor
			this  ();  // RULE : MUST be FIRST statement
			System.out.println("Param Constr");
			//this  ();  // can not be in this LINE
		}
		A()
		{
			System.out.println("Def Constructor :Programmer Defined");
		}
}
class ThisApplcn2AsConstructorVer2
{
	public static void main(String args[])
	{
		A aObj=new A(1); // first called Param constr
	
	}
}