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
class InheritanceProg01SuperRefSubObjVer3
{
  public static void main(String args[])
  {
    SubClass objRef=new SuperClass();
             objRef.methodOfSub();
  }
}