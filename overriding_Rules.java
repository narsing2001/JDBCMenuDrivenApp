package narsing.patil;
/*
overriding in java occurs when a subclass or child class implements a method that
* is already defined in the superclass or base class
-when a subclass provides its own version of a method that is already defined in its superclass we called as method overriding
-the subclass method must match the parent class method name,parameters and return type
-Name ,Parameters and return type must match the parent method
-java picks which method to run based on the object type not just variable/reference type
-static method cannot be overridden instead they hidden this concept is called is called the method overriding
since static method belongs to class not object if we try to declare override method with the same signature with static keyword the method in the child class is hidden called the method overriding
  */
/*A1 class defines base functionalities like move() abd eat() the B1 class inherit
from A1 and override the move() method to provide a specific behaviour both classes can access their own methods
when creating a B1 object calling a move() execute the overridden method
 */
class A1{
    void move(){
        System.out.println("animal-A1 moving");
    }
    void eat(){
        System.out.println("animal-A1 eating");
    }
}
class B1 extends A1{
    @Override
    void move(){
        System.out.println("animal-A1 moving overriding");
    }
    void bark(){
        System.out.println("animal-B1 barking");
    }
}

public class overriding_Rules {
    public static void main(String[] args) {
        B1 b=new B1();
        b.move();
        b.bark();
        b.eat();
    }
}
