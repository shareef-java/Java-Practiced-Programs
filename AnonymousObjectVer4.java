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
class AnonymousObjectVer4
{
    public static void main(String[ ] args)
    {
		
		new A().x=1;          // constructed object without reference and field value given
		// but you can't see the value
	    new A().method();  // another object and  method accessed    without reference
		new A();          // 3rd object created
      
    }
}   

      