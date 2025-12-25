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
	     super.wishSomeone(); // can use super keyword HERE also in this CONTEXT
	  }
	
}
class  OverRidingMethodsAccessingOverriddenMethodVer2
{
	public static void main(String args[])
	{
		SubClass subObj=new SubClass();  
                 subObj.wishSomeone( );    
		           
		 
	}
}