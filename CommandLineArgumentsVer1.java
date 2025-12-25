// a unique method to receive input at the time of execution
// but without InputStatement like Scanner.. 
// only to send values (Actual arguments) thru command line (commandprompt)
class CommandLineArgumentsVer1
{ 
    public static void  main(String[] strArray)  
    {
        System.out.println(strArray[0]);  
        System.out.println(strArray[1]); 
		//System.out.println(strArray[2]); 
						   
    }
	
	    //<className>.<staticMethodName>("hi","Hello"); // actual args in call
	   // arguments separated by comma ',' and thru paranthesis '()'
	   //  NOTE: but for main you need not follow these rules  
}	
		   