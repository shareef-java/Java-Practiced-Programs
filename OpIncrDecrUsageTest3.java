class OpIncrDecrUsageTest3  
{
  
  public static void main(String[] args) 
  {
    int a=9;
       a++; //10
	   ++a; //11
	   System.out.println(a++); // 11   bcz prints 11 then becomes 12 in RAM
       System.out.println(++a ); //13   bcz first incr '12' by '13' then prints 
  }
   

}