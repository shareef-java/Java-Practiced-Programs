import static java.lang.System.*; //BCZ 'out' is a static field
class  StaticImportsVer4
{
   public static void main(String args[])
   {
          out.println("Hello"); //Now no need of System.out.println();
          out.println("Java");  //just only out.println();
    }
}