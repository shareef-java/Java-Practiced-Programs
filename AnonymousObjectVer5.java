class A 
{
	// fileds to intialize by default constructor ( provided by Programmer)
	int x;  // instance variable (inside obj)
	    A(int dx)
		{
			x=dx;
			System.out.println("\n\nobject created");
			System.out.println("x=" + x);
			//System.out.println("\n\n");
			
		}
	
	void method()
	{
		System.out.println("method() executed");
	}
}
class AnonymousObjectVer5
{
    public static void main(String[ ] args)
    {
		new A(2);
		new A().x=1;          // constructed object without reference and field value given
		// but you cant see it
		new A(3);          // 3rd object created
      
    }
}   

      