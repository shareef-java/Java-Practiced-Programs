class ArraysUsageVer2
{
  public static void main(String[] args)  
  {
	//int[] arr=new int[3]; // DECLARATION
	
	/* FOR VARIABLES, we use
       int x; // declaration
         x=5;// assignment (or) defining
		 WHERE AS int x=5; // Initialization
     */
	// To store values : METHOD-2 (INITIALIZATION of an ARRAY)
	
	int[] arr={8,5,3}; // without 'new' and size
			
	for(int i:arr)
      System.out.println(i);
		
  }
}