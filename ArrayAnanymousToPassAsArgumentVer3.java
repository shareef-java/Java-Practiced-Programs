class ArrayAnanymousToPassAsArgumentVer3
{ 
              static void   printArray(int[] arrayRef)
				            {
					          // traditional for Loop
							    for(int i=0;i<=arrayRef.length-1;i++)  
								      System.out.print(arrayRef[i]+" " );
								  
					          System.out.println();  // only to move cursor to next LIne
				            }

      public static void  main(String[] args) // static method
                          {
                            // Threee Ananumous Array s
						    printArray(new int[] {10,20,30,40,50});  
					             
						    printArray(new int[] {8,1,4});  
							     
						    printArray(new int[] {10,20,30,40,50,60,70,80});  
                          }
}	
		   