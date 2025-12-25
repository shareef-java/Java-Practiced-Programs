import java.util.*;
class Main
{
   public static void main(String[] args)
   {
     Queue qRef;  //can't create object bcz it is an interface
     LinkedList llObj=new LinkedList();
                   qRef=llObj;  
        qRef.add(10);
        qRef.add(9.99);
        qRef.add("Java");
        qRef.add(10);
		qRef.add(null); //5th element
    System.out.print(qRef);
    System.out.print("\nFRONT : ");
   
    Iterator itr=qRef.iterator();
    while(itr.hasNext())
         System.out.print(itr.next()+"  ");
	 
         try
         { 
          System.out.println("\nRemoved :" + qRef.remove());
          System.out.println("Removed :" + qRef.remove());
          System.out.println("Removed :" + qRef.remove());
          System.out.println("Removed :" + qRef.remove());
          System.out.println("Removed :" + qRef.remove());// 5th element also removed
		System.out.println("Removed :" + qRef.remove()); //again tried to remove from empty queue
		}
        catch(NoSuchElementException nsee)
        {
           System.out.println("Queue is EMPTY");
        }
		System.out.print(qRef);
     
  }
}

