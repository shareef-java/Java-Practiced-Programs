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
	  
	    for(Object obj : stObj) // instead of OLD Enumerarion and NEW Iterator interfaces
				 System.out.println(obj); 

				  
    }
}   