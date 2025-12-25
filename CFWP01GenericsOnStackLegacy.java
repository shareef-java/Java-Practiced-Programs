import java.util.*;
class Main
{
   public static void main(String[] args)
   {
	   // wish to store SPECIFIC objects only
      Stack<String> st=new Stack<>();  
        st.addElement("C"); 
        st.addElement("C++");
        st.addElement("Java");
        //st.addElement(10);
      System.out.println("Stack's objects(elements):-"+st);
      System.out.println(st.peek());   
       
  }
}