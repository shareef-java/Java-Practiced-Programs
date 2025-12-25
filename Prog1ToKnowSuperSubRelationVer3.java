class SuperClass
{	     
	  SuperClass()
      {
		System.out.println("Super class constructor executed...");
	  }   
}
class  SubClass extends SuperClass
{
      SubClass()
      {
		// hidden code : super();
		System.out.println("Sub class constructor executed...");
	  }
}
class Prog1ToKnowSuperSubRelationVer3
{
    public static void main(String[ ] args)
    {
      SubClass subObj = new  SubClass();  
                  
    }
}   

      