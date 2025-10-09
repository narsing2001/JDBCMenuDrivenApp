package narsing.patil;
/* why override methods
- change how a parent class method works in a suclass
-it enables polymorphism, that let one method call adapt to different object at runtime
-reuse method names logically instead of creating new one for minor changes
-------------------------------
1.access modifier rules in method overriding
----------
a subclass method can make an overridden method more accessible e.g upgrade protectedto public , but not less
if you are trying to hide the method for example:downgrade to public to private causes compiler errors
--------------------
below child legally override m2() with broder public access, but cannot override m1() because it private in the parent
-----------------------------------------------------
Private methods are not overridden — they are not visible to child classes.
----------
Access modifier rules in overriding:
You can make the access broader, but not narrower.
E.g., protected in parent → public in child ✅
public in parent → private in child ❌ (Compile-time error)

 */
class Parent1{
    //private methods are not overridden
    private void m1(){
        System.out.println("parent m1() private method");
    }
    protected void m2(){
        System.out.println("parent m2() protected method");
    }

}
class Child1 extends  Parent1{
    //new m1() method unique to child class
    private void m1(){
        System.out.println("private m1() child method ");
    }
    @Override
    public void m2(){
        System.out.println("m2() public override method in child class");
    }
}
public class overriding_Rules2 {
    public static void main(String[] args) {
        Parent1 p1 = new Parent1();
        p1.m2();  // ✅ prints: parent m2() protected method
// p1.m1(); ❌ ERROR: m1() is private, not accessible from outside

        Child1 c1 = new Child1();
        c1.m2();  // ✅ prints: m2() public override method in child class
// c1.m1(); ❌ ERROR: m1() is private in Child1, not accessible outside Child1

        Parent1 p2 = new Child1();
        p2.m2();  // ✅ prints: m2() public override method in child class
      //  p2.m1();  // ❌ COMPILATION ERROR! m1() is not visible



    }
}
