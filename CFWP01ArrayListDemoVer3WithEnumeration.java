// to access objects one by one using CURSOR-1 Legacy Enumerartor Interface
import java.util.ArrayList;
import java.util.Enumeration; 

class Main
{
  public static void main(String[] args)
  {
    ArrayList aLObj=new ArrayList();
		      aLObj.add(2);
		      aLObj.add(1.2);
	          aLObj.add("Hai");
		      aLObj.add(null);
    Enumeration enuRef=aLObj.elements();  
                do
				   System.out.println(enuRef.nextElement());
				while (enuRef.hasNextElement());
					
  }
}