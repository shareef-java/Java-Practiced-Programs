class A 
{
	  int x; // default access
	
	
}
class ObjectsCreationShallowCopyVer2
{ 
    public static void  main(String... args)   
    { 
	    A aObj1=new A();
		  aObj1.x=10;
		System.out.println("aObj1.x="+aObj1.x);//10
		
		A aObj2= aObj1; // HERE one object reference is copied
		System.out.println("aObj2.x="+aObj2.x);   
		
		aObj1.x=aObj1.x+10; // aObjj1.x gets incremented
		System.out.println("aObj2.x="+aObj2.x); // what is the value displayed???
		System.out.println("aObj1.x="+aObj1.x); 
    }
   
}	
		   