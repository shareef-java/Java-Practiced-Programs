import java.util.Vector;  
class CFWP01DemoLegacyClassVectorVer8
{
    public static void main(String[] args)
    {
		Vector v=new Vector(); // default 10
		       for (int e=1;e<=10;e++)
				   v.add(e); // Integer objects
	
	  // programmer access objects from collection object
	  		   for ( Object eachObj : vectorObj ) 
			       System.out.println(eachObj); 
	}
}







