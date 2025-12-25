import java.util.Stack;     //Stack class  
class Main
{
   public static void main(String[] args)
   {
      Stack stObj=new Stack();
      
            stObj.push(10);
            stObj.push(9.99);
            stObj.push("Java");
      System.out.println(stObj);
	  System.out.println("---------------\nStacked Order\n---------------");
	  
	        for(int i=2;i>=0;i--) // Traditional for LOOP
				 System.out.println(stObj.get(i)); 

				  
    }
}   