package narsing.patil;
/*
if the superclass overridden method does not throw an exception then
the subclass overriding method can only throw unchecked exception
throwing the a checked exception will lead to a compile time error
-------------------------------------------------------------------------------------------------------
thus below example show that the superclass overridden method does not throw an exception, the subclass override method can only throw the exception
java.lang.Throwable
├── java.lang.Exception           ← Checked
│   ├── java.io.IOException       ← Checked
│   │   └── java.io.FileNotFoundException ← Checked
│   └── java.sql.SQLException     ← Checked
│
└── java.lang.RuntimeException    ← Unchecked
    ├── NullPointerException      ← Unchecked
    ├── ArithmeticException       ← Unchecked
    └── IndexOutOfBoundsException ← Unchecked

 */
class Parent3{
    void m1(){
        System.out.println("from m1 method");
    }
    void m2(){
        System.out.println("from m2 method");
    }
}
class Child3 extends Parent3{
    //no issue while throwing unchecked exception
    @Override
    void m1() throws ArithmeticException {
        System.out.println("m1 method overrride");
    }

   /* //compiling-time error issue while throwing checked exception
    @Override
    void m2() throws  Exception {
        System.out.println("m2 method override");
    }
    */
}
public class OverridingException {
    public static void main(String[] args) {

    }
}
