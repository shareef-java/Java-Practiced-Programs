class  A 
{

	final   void wishSomeone()   // overRIDDEN method : NOT EXECUTED
			{
				System.out.println("method of Super Class");
			}	 
	
}
class  B  extends A 
{
		    void wishSomeone()   // overRIDING method to Update existing method of Super class
			{  
	     		System.out.println("method of Sub Class"); 
	    
			}
	   
}
class  ModifierFinalWithMethodsVer1
{
	public static void main(String args[])
	{
		B   bObj=new B();  
            bObj.wishSomeone();     
	}
}