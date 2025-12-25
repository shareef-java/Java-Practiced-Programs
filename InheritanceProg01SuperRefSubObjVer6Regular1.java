class SuperClass
{
    void method()
         {
           System.out.println("EXECUTED :SuperClass:-->methodOfSuper()");
         }
}
class SubClass extends SuperClass
{
    void method()  // OVERRIDING  
         {
           System.out.println("EXECUTED :SubClass:-->methodOfSub()");
         }
}
class InheritanceProg01SuperRefSubObjVer6Regular1
{
  public static void main(String args[])
  {
    SubClass objRef=new SubClass();
             objRef.method(); 
  }
}