class OpIncrDecrUsageCase_01 // '_' is a valid token as an idetifier : alphabet
{
   // this '_' ( underscore is a keyword in Java 9 so gets an ERROR
   // this is Jva 8, so OK
  public static void main(String[] args) 
  {
   int a=5,b=5 ;
       a++;
	   ++b;
	   System.out.println("a=" + a);
       System.out.println("b=" + b);
  }
   

}