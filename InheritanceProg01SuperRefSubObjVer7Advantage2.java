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
           System.out.println("EXECUTED :SubClass1:-->methodOfSub()");
         }
}
class SubClass2 extends SubClass1
{
    void method()  // OVERRIDING  
         {
           System.out.println("EXECUTED :SubClass2:-->methodOfSub()");
         }
}
class InheritanceProg01SuperRefSubObjVer7Advantage2
{
  public static void main(String args[])
  {
    SuperClass superObjRef;  //  NOTE: it is only ONE ref of super class
	           superObjRef=new SubClass1();
               superObjRef.method();
			   
			   superObjRef=new SubClass2();
               superObjRef.method();
			   
			   superObjRef=new SuperClass();
               superObjRef.method();
  }
}