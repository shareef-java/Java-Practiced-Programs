//With Lambda Expression
@FunctionalInterface  //It is optional  
interface Drawable
{  
     void draw(); // no argument passed and has single abstract method
	 
} 

public class LambdaExpnVer5WithLambda 
{  
    public static void main(String[] args) 
	{  
        int width=10;  
          
        //with lambda  
        Drawable dRef= ()->System.out.println("Drawing width=" + width);  
                            
						  
        dRef.draw(); // call 
    }  
}  
