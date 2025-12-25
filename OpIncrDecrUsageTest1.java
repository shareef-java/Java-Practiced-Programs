class OpIncrDecrUsageTest1  
{
  
  public static void main(String[] args) 
  {
    int a=9,b=9;
      
	   System.out.println("a=" + a++);// first prints '9' then post  incr
       System.out.println("b=" + ++b);// first incr pre usage, then prints '10'
  }
   

}