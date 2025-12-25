import java.util.LinkedList;  
class Main
{
    public static void main(String[] args)
    {
		LinkedList lL=new LinkedList();
		    for (int e=1;e<=10;e++)
				   lL.add(e);
		System.out.println(lL);	   
	  
	  // programmer accessing thru Traditional for Loop	
		   //int i=0;
		   for (int i=0;i<=9;i++)
				          //System.out.println(lL.elementAt(i));
			System.out.print(lL.get(i)+ "   ");
			
			System.out.println();
	 // programmer accessing thru Enhanced for Loop
	  		   for ( Object o : lL ) 
			       System.out.println(o); 
	
	}
}







