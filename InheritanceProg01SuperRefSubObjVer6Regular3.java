class SuperClass
{
    void method()
         {
           System.out.println("EXECUTED :SuperClass:-->methodOfSuper()");
         }
}
class SubClass1 extends SuperClass
{
    void method()  // OVERRIDING  
         {
		   super.method(); 
           System.out.println("EXECUTED :SubClass1:-->methodOfSub()");
         }
}
class SubClass2 extends SubClass1
{
    void method()  // OVERRIDING  
         {
		   super.method();
           System.out.println("EXECUTED :SubClass2:-->methodOfSub()");
         }
}
class InheritanceProg01SuperRefSubObjVer6Regular3
{
  public static void main(String args[])
  {
    SubClass2 objRef=new SubClass2();
              objRef.method(); 
  }
}