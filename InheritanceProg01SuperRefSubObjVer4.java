class SuperClass
{
    void methodOfSuper()
         {
           System.out.println("EXECUTED :SuperClass:-->methodOfSuper()");
         }
}
class SubClass extends SuperClass
{
    void methodOfSub()   
         {
           System.out.println("EXECUTED :SubClass:-->methodOfSub()");
         }
}
class InheritanceProg01SuperRefSubObjVer4
{
  public static void main(String args[])
  {
    SuperClass objRef=new SubClass();  // required concept-->UpCasting_> generally acceptable name
               objRef.methodOfSub();  //ERROR
  }
}