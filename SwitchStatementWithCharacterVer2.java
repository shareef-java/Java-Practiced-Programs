// NOTE that all the cases has float-type
class Main
{
 public static void main(String[] args) 
 {
	        char ch='b';
			 switch(ch)// 'n' becomes float type
			 {
				case 'A' :
				case 'a':
				   System.out.println("Ant");
				       break;   
				case 'B':
				case 'b':
        				System.out.print("Butterfly");
				        break;	 
					    
				case 'C':
				case 'c':
				      System.out.println("cockroach");
					  break;  
				default:  
			           System.out.println("please enter between 'A' and 'C' only!!!");
			}
                       
 }

}
