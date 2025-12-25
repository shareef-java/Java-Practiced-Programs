// without import
class ArrayOfStringsVer3
{ 
    public static void  main(String[] args)  
   {
        String[] strArray=new String[3];
	    java.util.Scanner scObj= new java.util.Scanner(System.in);
		System.out.println("Input 3 friends names?");
		  // input thru user
		for(int i=0;i<=2;i++)	
			strArray[i]=scObj.nextLine(); // try with next()
		
		     //strArray[i]=scObj.next(); // to receive a token only(word)
             // drawback: receives only one word in a sentence: sollution nextLine()method
				
		// enhanced for Loop to display strings
        for(String str: strArray)				
		   System.out.println(str);

						   
    }
}	
		   