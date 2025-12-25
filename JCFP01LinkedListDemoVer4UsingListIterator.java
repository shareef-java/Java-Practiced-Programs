import java.util.*;
class Main
{
public static void main(String[] args)
{
  LinkedList llObj=new LinkedList();
        llObj.add(10);
        llObj.add(9.99);
        llObj.add("Java");
   llObj.addFirst('A');
   llObj.addLast('Z');
  System.out.println(llObj.getFirst());
  System.out.println(llObj.getLast());
  
   System.out.println("Total LinkedList"+llObj);
   System.out.println("Forward List:-");
   ListIterator lit=llObj.listIterator(0);  // start from index '0' means beginning
         while(lit.hasNext())
           System.out.print(lit.next()+" ");
    
   System.out.println("\n\nBackward List:-");
        int lastInd=llObj.size();
            lit=llObj.listIterator(lastInd); // used the same lit reference again
    
	    while(lit.hasPrevious())
            System.out.print(lit.previous()+" ");
    
  }
}

