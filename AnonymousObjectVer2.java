class A 
{
	// no fileds to intialize by default constructor ( but provided by Java)
	void method()
	{
		System.out.println("method() executed");
	}
}
class AnonymousObjectVer2
{
    public static void main(String[ ] args)
    {
		new A   ();       // constructed object without reference and constructor called
	    new A().method(); // another object and  method accessed    without reference
		
      
    }
}   

      