//With Lambda Expression
@FunctionalInterface  //It is optional  
interface Drawable
{  
     void draw(); // no argument passed and has single abstract method
	 
} 

public class LambdaExpnVer4WithLambda 
{  
    public static void main(String[] args) 
	{  
        int width=10;  
          
        //with lambda  
        Drawable dRef= ()->{  
                             System.out.println("Drawing width=" + width); // single statememnt 
                           };  // can remove BRACES
						  
        dRef.draw(); // call 
    }  
}  
