import java.util.*;
class Main
{
   public static void main(String[] args)
   {
      Stack st=new Stack();  
        st.addElement(10); 
        st.addElement(9.99);
        st.addElement("Java");
 
      System.out.println("Stack's objects(elements):-");
       Iterator ite=st.iterator();

       while(ite.hasNext())
                 System.out.println( ite.next());      
       
  }
}