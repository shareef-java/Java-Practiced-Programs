import java.util.Stack;     //Stack class
class Main
{
   public static void main(String[] args)
   {
      Stack stObj=new Stack();// only def constructor with empty
      
            stObj.push(10);
            stObj.push(9.99);// heterogenous???
            stObj.push("Java");
      System.out.println(stObj);
	  
      System.out.println("TOP element :"+stObj.peek()); 
	  //System.out.println(stObj.search(9.99));
	        int   p=stObj.search("Java");// NOT '9.99' so returns -1
	              if (p == -1)
					  System.out.println( "NOT Found");					 
				  else
					  System.out.println( "Found at position :"+ p); 
            stObj.pop();// Last In is "Java" removed
            stObj.pop();
            stObj.pop();
	  System.out.println(stObj.search(9.99));	
       System.out.println(stObj); 
      // System.out.println(stObj.peek()); 
    }
}   