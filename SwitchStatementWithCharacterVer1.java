// NOTE that all the cases has float-type
class Main
{
 public static void main(String[] args) 
 {
	        char ch='b';
			 switch(ch)// 'n' becomes float type
			 {
				case 'A' :System.out.println("Ant");
				       break;   
				case 'B':
        				System.out.print("Butterfly");
				        break;	 
					    
				case 'C':
				      System.out.println("cockroach");
					  break;  
				default:  
			           System.out.println("please enter between 'A' and 'C' only!!!");
			}
                       
 }

}
