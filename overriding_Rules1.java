package narsing.patil;
/* method overriding is a key concept in java that enables run-time
polymorphism.it allows a subclasses to provide its specific implementation for a method inherited from a parent class
---------------------------------------------
example demonstrate runtime polymorphism in java where the show() method is overridden in the child class and
method called is depend on the object type at runtime
 */
class Parent{
    void show(){
        System.out.println("parent show");
    }
}
class Child extends Parent{
    @Override
    void show() {
        System.out.println(" child show");
    }
}
public class overriding_Rules1 {
    public static void main(String[] args) {
//if the parent type is refers to the parent object then parent show is called
        Parent p1=new Parent();
        p1.show();
//if the parent type is reference is reference to the child class show method this is called the runtime polymorphism
        Parent p2=new Child();
         p2.show();
    }
}



