// no import statement by user : BUT internally java imports java.lang.*;
 class  A 
{

	final    void wishSomeone()   // final method  prevents from overriding
			{
				System.out.println("method-1 of Super Class");
			}
	 	void wishTeacher()   // NON  final method  cab be overridden from subclass
			{
				System.out.println("method-2 of Super Class");
			}
	
}
class  B  extends A 
{
	        @Override
		    void wishSomeone()   // can not override
			{  
	     		System.out.println("method-1 of Sub Class"); 
	    
			}
			 @Override
			void wishTeacher()   // can override
			{
				System.out.println("method-2 of Sub Class");
			}
	   
}
class  ModifierFinalWithMethodsVer6
{
	public static void main(String args[])
	{
		B   bObj=new B();  
            bObj.wishSomeone();  
			bObj.wishTeacher();
	}
}