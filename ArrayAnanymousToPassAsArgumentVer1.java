class ArrayAnanymousToPassAsArgumentVer1
{ 
              static void   printArray(int[] ref)
				            {
					           //System.out.println(ref );
					          // traditional for Loop
							  
							  for(int i=0;i<=2;i++)
								  System.out.println(ref[i] );
					 
				            }

      public static void  main(String[] args) // static method
                          {
                            //  int[] arrayref={10,20,30}; // without new bcz it has '[]' and 'ref'
                            //  printArray(ref);  // Array Ref passedstatic method of the same class
						     printArray(new int[] {10,20,30}); // Ananymous Array (no Ref HERE)
					    // ABOVE ARRAY CREATED ONLY ONCE not accessing from HERE
                          }
}	
		   