package narsing.patil;

import java.io.FileNotFoundException;
import java.io.IOException;

/*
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
    ├── ArrayIndexOutOfBoundsException  ← Unchecked
----------------------------------------------------------------------------------------------------------
1.if the superclass method throws a checked exception, the subclass overridden method in subclass can throw:
-throw the same exception
-throw subclass exception (according  to exception hierarchy)
-or throw no exception at all
-but it cannot throw a new or broader checked exception
------------------------------------------------------------------------------------------------------------------------
2.when superclass method does not throw any checked exception than
overriding method cannot declare any checked exceptions
but you can still throw unchecked (runtime) exception
----------------------------------------------------------------------------------------------------
3.Unchecked Exception(RuntimeException and its subclasses)
==>we can throw unchecked exception in both superclass and subclass method without restriction
i.e the overriding method can throw any runtime (unchecked) exception regardless of the superclass method
-------------------------------------------------------------------------------------------------------------------
| #  | Superclass Throws  | Subclass Throws                 | Valid?      | Reason                                                    |
| -- | ------------------ | ------------------------------- | ----------- | ----------------------------------------------------------|
| 1  | ✅ Checked         | ✅ Checked (same/narrower)     | ✅ Valid   | Subclass can throw same or narrower checked exception      |
| 2  | ✅ Checked         | ❌ Checked (broader/different) | ❌ Invalid | Subclass cannot throw new or broader checked exceptions    |
| 3  | ✅ Checked         | ✅ Unchecked                   | ✅ Valid   | Unchecked exceptions are allowed freely                    |
| 4  | ✅ Checked         | ❌ No Exception                | ✅ Valid   | Subclass can choose not to throw anything                  |
| 5  | ✅ Unchecked       | ✅ Unchecked                   | ✅ Valid   | Unchecked exceptions can be overridden without restriction |
| 6  | ✅ Unchecked       | ❌ Checked                     | ❌ Invalid | Subclass cannot introduce new checked exceptions           |
| 7  | ✅ Unchecked       | ❌ No Exception                | ✅ Valid   | Subclass can ignore exception                              |
| 8  | ❌ No Exception    | ✅ Checked                     | ❌ Invalid | Cannot introduce new checked exceptions                    |
| 9  | ❌ No Exception    | ✅ Unchecked                   | ✅ Valid   | Unchecked exceptions allowed                               |
| 10 | ❌ No Exception    | ❌ No Exception                | ✅ Valid   | Nothing is thrown in either method                         |
-------------------------------------------------------------------------------------------------------------------------------------|
 */

//Valid Example--------------------------------------------------
class Parent4{
    //IO is superclass
    void read() throws IOException {
        System.out.println("Declared with IO exception");
    }
}
class Child4 extends Parent4{
    //we can declare same or Subtype exception according to exception hierarchy
    //IOException or FIleNotFoundException is valid same or subclass type according to hierarchy structure
    @Override
    void read() throws  FileNotFoundException{

    }
}
/*invalid example
-----------------------
Rule.1
-------------------------------------------------------
class Parent {
    void readFile() {}
}
class Child extends Parent {
    @Override
    void readFile() throws IOException {}  // ❌ Compile-time error
}
------------------------------------------------------------------
❌ Example – Invalid Override with New/Broader Checked Exception:
-----------------------------------------------------------------
class SuperClass {
    void method() throws IOException {}
}

class SubClass extends SuperClass {
    @Override
    void method() throws Exception {}  // ❌ Error: broader checked exception
}
=================================================
Rule-2:
----------------
❌ Example – Invalid:
class SuperClass {
    void method() {
        // no exception
    }
}
class SubClass extends SuperClass {
    @Override
    void method() throws IOException {  // ❌ Compile-time error
        // not allowed
    }
}
✅ You can still throw unchecked (runtime) exceptions.


 */
public class OverridingException1 {
    public static void main(String[] args) {

    }
}
