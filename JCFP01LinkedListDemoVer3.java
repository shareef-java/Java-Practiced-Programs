// Demonstrate LinkedList.
import java.util.*;
class Main
{
  public static void main(String args[]) 
  {
     LinkedList<String> lL = new LinkedList<String>(); // only homogenous objects
					lL.add("C");
					lL.add("D");
					lL.add("E");
	System.out.println("LINKED LIST now : " + lL);
					lL.addLast("F");
					lL.addFirst("A");
    System.out.println("LINKED LIST now Becomes : " + lL);
				lL.add(1, "B");
    System.out.println("Final contents of LinkedList : " + lL);
                           // Remove elements from the linked list.
    lL.remove("D");
    lL.remove(2);
    System.out.println("LinkedList after deleting 'D'  and index 2("C") : "+lL);
                         // Remove first and last elements.
    lL.removeFirst();
    lL.removeLast();
    System.out.println("LinkedList after deleting first and last: "+lL);
                         // Get and set a value.
    String str = lL.get(1); //"E"
                               // if place 2 then runtime ERROR of interpreter
    lL.set(0, str + "GO");
                              // if place 2 then runtime ERROR of interpreter
    System.out.println("LinkedList after change: " + lL);
  }
}