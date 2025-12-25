class ArraysUsageVer1
{
  public static void main(String[] args) // Java style
  {
	// int arr1[]=new int[3]; // c/c++ style
	// or
	int[] arr=new int[3];  // Java style
	
	 // To store values : METHOD-1
		// arr=8; // ERROR bcz 'arr' is not a single variable it's an arrayReference
	// typical to use like this lengthy code
	    arr[2]=3;
        arr[1]=5;
        arr[0]=8; // indexes may in any order		
		
	System.out.println(arr); // NOT values only reference of Array object
	
	// To read&display values : METHOD-1 (ALL ARRAY LOCATIONS specified)
	  System.out.println(arr[0]+ "  " +arr[1]+ "  " +arr[2]);	// typical to use like this
	
	// To read&display values : METHOD-2 (using TRADITIONAL	for Loop)
	for(int index=0;index<=2;index++)
		System.out.print(arr[index]+ "\t");
	// To read&display values : METHOD-3 (using ENHANCED for Loop)
	System.out.println();
	System.out.println("\nUsing Enhanced for Loop:-");
	for(int i:arr)
      System.out.println(i);
		
  }
}