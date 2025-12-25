class SuperClass
{	     
	  SuperClass(int a) // NOT a default constructor: so Java will not call this
      {
		System.out.println("Super class constructor executed...");
	  }   
}
class  SubClass extends SuperClass
{
        //super(); // this is wriiten by Java 
		// so it does not matches the constructor defined above
		// so ERROR
   
}
class Prog1ToKnowSuperSubRelationVer5
{
    public static void main(String[ ] args)
    {
      SubClass subObj = new  SubClass();  
                  
    }
}   

      