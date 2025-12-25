interface A 
{
	// this method by defauly becomes an abstarct
	void show() // fully defined(body):concrete methods
	{
		System.out.println("Executed : show()");
    }
}
class  DefaultMethodsVer1
{    
	public static void main(String args[])
	{
		A aObj=new A();
          aObj.show();		
		 
	}
}