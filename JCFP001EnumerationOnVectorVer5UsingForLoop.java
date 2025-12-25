import java.util.*; 

class Main
{
    public static void main(String[] args)
    {
		Vector vectorObj=new Vector(); // default 10
		       
				   vectorObj.add(1); 
	               vectorObj.add(1.2);
				   vectorObj.add("hi Bro");
				   vectorObj.add('A');
	System.out.println("Thru object in o/p statement : "+vectorObj);
	  // programmer access objects from collection object
	System.out.println("Thru Traditional for Loop :-");  
    for(Enumeration enuRef=vectorObj.elements(); enuRef.hasMoreElements();           )
		                                         System.out.println(enuRef.nextElement());
                		
		
	}
}







