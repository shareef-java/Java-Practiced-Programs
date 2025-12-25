// JCFHashMapVer1.java
import java.util.*;
class Main
{
   public static void main(String[] args)
   {
      HashMap hMap=new HashMap();
			//hMap.add("sachin");// add() of Collection will not work HERE
			hMap.put("Kohli",500);// key "kohli" and value 500 in order will be taken
			hMap.put("Dhavan",400);
			hMap.put("Raina",100);
			hMap.put("Dhoni",300);
      System.out.println(hMap); // {Kohli=500, Dhavan=400, Dhoni=300,Raina=100}
	        hMap.put("Kohli",500); // trying to add "kohli" as duplicate
	  // NO compiletime or runtime ERROR but  not included in Map
     System.out.println("oldKey Dhoni : "+hMap.put("Dhoni",600)); // changed to 600
     System.out.println("\nKey Set and Value Set :---");
         
		 Set s=hMap.keySet();
         System.out.println(s); // {Kohli, Dhavan, , Raina, Dhoni}
		 
         Collection c=hMap.values();
         System.out.println(c); //[500, 200, 600, 100] // see '600' not '300'
		 
    System.out.println("\nEntry Set :---");
            Set s1=hMap.entrySet(); // observe objects received by Set not Map
    System.out.println(s1); //[ kohli=500, Dhavan=400, Dhoni=600,Raina=100 ]

           Iterator itr=s1.iterator();
           while( itr.hasNext() )
            {
				 Map.Entry me=(Map.Entry)itr.next();
                 System.out.println(me.getKey()+"......"+me.getValue()); 
	         if (me.getKey().equals("Dhavan"))
	                     me.setValue(1000);
            }
      System.out.println(hMap);
   }
}