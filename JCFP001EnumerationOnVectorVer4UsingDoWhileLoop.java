import java.util.Vector; 
import java.util.Enumeration;  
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
	    Enumeration enuRef=vectorObj.elements();
		            do
					   System.out.println(enuRef.nextElement());
                    while(enuRef.hasMoreElements());		
		
	}
}







