class Arrays2DimensionalVer1
{
  public static void main(String[] args)  
  {
	//int[2][3] arr=new int[2][3];  ERROR      //DECLARATION   
	
	int[][] arr=new int[2][3];   //DECLARATION
	
	for(int r=0;r<=1;r++)
	{
		for(int c=0;c<=2;c++) // print columns in a row
	        System.out.print(arr[r][c]+ "  " );
        // after above condition false control reaches HERE
		System.out.println();
    }

	
  }
}