import java.util.*;      
class CFWLegacyEnumerationForStack
{
   public static void main(String[] args)
   {
      Stack stObj=new Stack();
      
            stObj.push(10);
            stObj.push(9.99);
            stObj.push("Java");
     System.out.println("Stack's objects(elements):-");
      Enumeration enuRef=stObj.elements();

       while(enuRef.hasMoreElements())
                 System.out.println( enuRef.nextElement());
    
       //System.out.println(stObj); 
    
    }
}   