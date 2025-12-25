import java.util.*;
class Main
{
  public static void main(String[] args)
  {
    ArrayList alObj=new ArrayList(); //capacity=10
	             alObj.add(2);
                 alObj.add(123.456);
	             alObj.add("Java");
    System.out.println(alObj);		 
    
           Iterator iteRef=alObj.iterator();
                  while(iteRef.hasNext())
                      System.out.println(iteRef.next());  

			for(Object  obj:alObj)
                System.out.println(obj);				
         
  }
}