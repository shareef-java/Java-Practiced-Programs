//Without Lambda Expression
 
interface Drawable   // Functional Interface
{  
    void draw();  // single abstract method (SAM interface) 
	 
}  
class LambdaExpnVer1WithoutLambda 
{  
    public static void main(String[] args) 
	{  
        int width=10;  
  
        //without lambda, Drawable implementation using anonymous inner class  
        Drawable dRef=new          Drawable()  // this stmt ends with ; specified at the end
		                    {  
                               public void draw()
							   {
								  System.out.println("Drawing width= "+width);
							   }  
                            }; 
							
        dRef.draw();  // call
    }  
}  
