//With Lambda Expression
//@FunctionalInterface  //It is optional  
interface Drawable
{  
     void draw(); // no argument passed 
	 void disp();
} 

public class LambdaExpnVer2WithLambda 
{  
    public static void main(String[] args) 
	{  
        int width=10;  
          
        //with lambda  
        Drawable dRef= ()->{  
                             System.out.println("Drawing width=" + width);  
                           };  
						  
        dRef.draw(); // call 
    }  
}  
