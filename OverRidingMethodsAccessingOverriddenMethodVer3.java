class  SuperClass 
{

   void wishSomeone()   // overRIDDEN method : NOT EXECUTED
   {
     System.out.println("Hello friend? How are You?");
   }	 
	
}
class  SubClass extends SuperClass
{
	
	  void wishSomeone()   
	  {  
	     
		 System.out.println("Hi Bro? Whats'Up?"); 
	    
	  }
	
}
class  OverRidingMethodsAccessingOverriddenMethodVer3
{
	public static void main(String args[])
	{
		SubClass subObj=new SubClass();  
                 subObj.wishSomeone( );    
		         // super.wishSomeone();  //  non-static variable super cannot be referenced from a static context 
		 
	}
}