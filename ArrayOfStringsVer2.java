class ArrayOfStringsVer2
{ 
    public static void  main(String[] args)  
   {
        String[] strArray={"Himesh Reddy","Naga Mallik","Hemanth Kumar"};
	    //System.out.println(strArray);   // not all strings only reference address(Hashcode)             
		// Traditional for Loop
		for(int i=0;i<=2;i++)				
		   System.out.println(strArray[i]);
        // enhanced for Loop
        for(String str: strArray)				
		   System.out.println(str);

						   
    }
}	
		   