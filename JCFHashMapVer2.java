import java.util.*;
class Main
{
   public static void main(String[] args)
   {
       HashMap hMap=new HashMap();
           hMap.put("10","Sachin");
       System.out.println(hMap);  // {10=Sachin}
           hMap.put("10","Tendulkar");
       System.out.println(hMap);  // {10=Tendulkar}
   }
}