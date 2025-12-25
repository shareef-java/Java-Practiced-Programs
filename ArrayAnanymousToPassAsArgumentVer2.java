class ArrayAnanymousToPassAsArgumentVer2
{ 
              static void   printArray(int[] ref)
				            {
					           //System.out.println(ref );
					          // traditional for Loop
							  
							  for(int i=0;i<=4;i++)
								  System.out.println(ref[i] );
					 
				            }

      public static void  main(String[] args) // static method
                          {
                           
						    //printArray(new int[] {10,20,30,40,50}); // Ananymous Array 
					            //suppose if we send less no. of values?? ERROR
						//  printArray(new int[] {8,1,4}); // ERROR at RUNTIME
							    //suppose if we send More no. of values?? LESS values displayed
						    printArray(new int[] {10,20,30,40,50,60,70,80}); // ERROR at RUNTIME	
                          }
}	
		   