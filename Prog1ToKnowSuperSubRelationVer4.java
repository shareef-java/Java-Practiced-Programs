class SuperClass
{	     
	  SuperClass()
      {
		System.out.println("Super class constructor executed...");
	  }   
}
class  SubClass extends SuperClass
{
   
    // Java defines default constructor and 
    // defines a staement super () as FIRST LINE

    // i.e., following is a code by Java
    /*
         SubClass()
		 {
			 super    ();  // call
		 }
	*/
}
class Prog1ToKnowSuperSubRelationVer4
{
    public static void main(String[ ] args)
    {
      SubClass subObj = new  SubClass();  
                  
    }
}   

      