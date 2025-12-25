class A //extends Object
{
	  int x; // default access
	// assume hashCode() method is inherited HERE
	
}
class ObjectsCreationShallowCopyVer1
{ 
    public static void  main(String... args)   
    { 
	    A aObj1=new A();
		  aObj1.x=10;
		System.out.println(aObj1.x);//10
		
		A aObj2=new A();
		System.out.println(aObj2.x);// ?? 2nd object created in HEAP
		
		System.out.println(aObj1);
		System.out.println(aObj2);
    }
   
}	
		   