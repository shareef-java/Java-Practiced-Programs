class A 
{
	void method()
	{
		System.out.println("method() executed");
	}
}
class AnonymousObjectVer1
{
    public static void main(String[ ] args)
    {
		A ref=new A();   // constructed object with reference
		   ref.method(); // method accessed using reference
		
      
    }
}   

      