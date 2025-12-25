class A 
{
	// fileds to intialize by default constructor ( provided by Programmer)
	int x;  // instance variable (inside obj)
	    A()
		{
			System.out.println("\n\nobject created");
			System.out.println("x=" + x);
			//System.out.println("\n\n");
			
		}
	
	void method()
	{
		System.out.println("method() executed");
	}
}
class AnonymousObjectVer3
{
    public static void main(String[ ] args)
    {
		new A();          // constructed object without reference and constructor called
	    new A().method(); // another object and  method accessed    without reference
		new A();          // 3rd object created
      
    }
}   

      