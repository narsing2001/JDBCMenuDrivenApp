package narsing.patil;
/*
1.final method cannot be overridden
=>if we don't want a method to be overridden, we declare it as final
2.static method cannot be overridden(method overriding)
==>when we define a static method  with the same signature as a static method in the base class, it is known as method hiding
-subclass instance method can override the superclass instance method
but subclass static method generate compile time when trying to override superclass instance method, subclass hides the static method in the superclass while no-static method can be overridden
3.private methods cannot be overridden
=>private method cannot be overridden as they are bonded during compile time, so we cannot override methods in the subclass
 */
class Parent2{
    //cannot be overridden
    final void show(){
        System.out.println("final method in the parent");
    }
//static method in the base class which will be hidden in subclass
static void m1(){
    System.out.println("static parent-m1 method");
}

void m2(){
    System.out.println("non-static method");
}
private void privateMethod1(){
    System.out.println("private in the superclass");
}
public void publicMethod1(){
    System.out.println("public method in the superclass------------------------------");
}
}

class Child2 extends Parent2{

   /*  void show(){
            //this would produce an error
    }
    */
 //m1 in base class hides m1() in child
 static void  m1(){
     System.out.println("static child-m1 method");
 }
 public void m2(){
     System.out.println("non-static m2 method");
 }

    private void privateMethod1(){
        System.out.println("private in the subclass");
    }
    @Override
    public void publicMethod1(){
        System.out.println("public method in the subclass-------------");
    }

}
public class overriding_Rules3 {
    public static void main(String[] args) {
        Parent2 p=new Child2();
        p.m1();
        p.m2();
        p.publicMethod1();

        Child2 p1=new Child2();
        p1.m1();
        p1.m2();
        System.out.println("call using the class name:");
        Parent2.m1();
        Child2.m1();
        p1.publicMethod1();

    }
}
/*
The call is resolved at compile time based on the declared type of the reference (not the actual object's class).
So when you write p.m1(), the compiler looks at the declared type of p — which is Parent2 — and calls Parent2.m1(), not Child2.m1() even if p points to a Child2 instance.



 */