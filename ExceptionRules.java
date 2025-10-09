package narsing.patil;

import java.io.FileNotFoundException;
import java.io.IOException;

/*
|-------------------------------------------------------------------------------------------------------------------------------------|
| #  | Superclass Throws  | Subclass Throws                | Valid?      | Reason                                                     |
| -- | -------------------| -------------------------------| ------------| -----------------------------------------------------------|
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
--------------------------------------------------------------------------------------------------------------------------------------|
 */

//📘SCENARIO 1: Checked → Checked (Same or Narrower) ✅--------------------------------------------------------------------------------------------
class SuperClass1{
    void read1() throws IOException {
        System.out.println("super read1");
    }
}
class SubClass1 extends  SuperClass1{
    @Override
    void read1() throws FileNotFoundException {   // ✅ valid (narrower)
        System.out.println("subclass read1");
        //✔ Allowed — FileNotFoundException is a subclass of IOException.
    }
}


//📕 SCENARIO 2: Checked → Checked (Broader or Different) ❌-------------------------------------------------------------------------------------
class SuperClass2 {
    void read2() throws FileNotFoundException {}
}
class SubClass2 extends SuperClass2 {
    //@Override
    /*
    void read2() throws IOException {   // ❌ invalid (broader)
    //✘ Not allowed — subclass cannot throw broader checked exceptions.
    }
    */
}


//📘 SCENARIO 3: Checked → Unchecked ✅-----------------------------------------------------------------------------------------------------------------
class SuperClass3 {
    void read3() throws IOException {}
}
class SubClass3 extends SuperClass3 {
    @Override
    void read3() throws NullPointerException {}  // ✅ unchecked allowed
//✔ Allowed — NullPointerException is unchecked.
}


//📘 SCENARIO 4: Checked → No Exception ✅-----------------------------------------------------------------------------------------------------------
class SuperClass4 {
    void read4() throws IOException {}
}
class SubClass4 extends SuperClass4 {
    @Override
    void read4() {
        // No exception
        //✔ Allowed — Subclass can remove exceptions.
    }
}


//📘 SCENARIO 5: Unchecked → Unchecked ✅--------------------------------------------------------------------------------------------------------
class SuperClass5 {
    void doSomething() throws RuntimeException {}
}
        class SubClass5 extends SuperClass5 {
            @Override
            void doSomething() throws ArithmeticException {}  // ✅ unchecked
          //✔ Allowed — both are unchecked.
}


//📕 SCENARIO 6: Unchecked → Checked ❌----------------------------------------------------------------------------------------------------------------------
class SuperClass6 {
    void doSomething1() throws RuntimeException {}
}
class SubClass6 extends SuperClass6 {
    /*@Override
    void doSomething1() throws IOException {}  // ❌ invalid
//✘ Not allowed — subclass cannot add checked exceptions not declared by the parent.
*/
}


//📘 SCENARIO 7: Unchecked → No Exception ✅--------------------------------------------------------------------------------------------------
class SuperClass7 {
    void doSomething2() throws RuntimeException {}
}
class SubClass7 extends SuperClass7 {
    @Override
    void doSomething2() {
        // No exception
        //✔ Allowed — subclass can drop exceptions.
    }
}


//📕 SCENARIO 8: No Exception → Checked ❌----------------------------------------------------------------------------------------------------------------
class SuperClass8 {
    void execute() {
                // no exception
    }
}
class SubClass8 extends SuperClass8 {
   /* @Override
    void execute() throws IOException {}  // ❌ invalid
    //✘ Not allowed — cannot introduce new checked exceptions.
   */
}


//📘SCENARIO 9: No Exception → Unchecked ✅--------------------------------------------------------------------------------------------------------------------------------
        class SuperClass9 {
            void execute() {
                // no exception
            }
        }
        class SubClass9 extends SuperClass9 {
            @Override
            void execute() throws NullPointerException {}  // ✅ unchecked
            //✔ Allowed — NullPointerException is unchecked.
        }


//📘 SCENARIO 10: No Exception → No Exception ✅-----------------------------------------------------------------------------------------------------------------------------
        class SuperClass10 {
            void action() {}
        }
        class SubClass10 extends SuperClass10 {
            @Override
            void action() {}
        //✔ Obviously valid — no exception anywhere.
        }


//✅ Example 11: Same unchecked exception--------------------------------------------------------------------------------------------------------------------------------------
        class SuperClass {
            void doSomething() throws RuntimeException {}
        }
        class SubClass extends SuperClass {
            @Override
            void doSomething() throws RuntimeException {}  // ✅ valid
            //✔ Valid — Same unchecked exception.
        }


//✅ Example 12: Different (unrelated) unchecked exception----------------------------------------------------------------------------------------------------------------------------------
        class SuperClass11 {
            void doSomething1() throws NullPointerException {}
        }
        class SubClass11 extends SuperClass11 {
            @Override
            void doSomething1() throws ArithmeticException {}  // ✅ valid
            //✔ Valid — Different unchecked exception; hierarchy does not matter.
        }


//✅ Example 13: Parent has unchecked, child throws nothing----------------------------------------------------------------------------------------------------------------------------------
        class SuperClass12 {
            void doSomething2() throws IllegalArgumentException {}
        }
        class SubClass12 extends SuperClass12 {
            @Override
            void doSomething2() {
                // no exception thrown
                //✔ Valid — Subclass can remove unchecked exceptions.
            }
        }

//✅ Example 14: Parent throws no exception, child throws unchecked-------------------------------------------------------------------------------------------------------------
        class SuperClass13 {
            void process() {
                // no exception
            }
        }
        class SubClass13 extends SuperClass13 {
            @Override
            void process() throws ArrayIndexOutOfBoundsException {}  // ✅ valid
            //✔ Valid — Unchecked exception allowed even if parent has none.
        }
public class ExceptionRules {
    public static void main(String[] args) {
        // SCENARIO 1
        SuperClass1 obj1 = new SubClass1();
        try {
            obj1.read1();
        } catch (IOException e) {
            System.out.println("Caught IOException in Scenario 1: " + e);
        }

        // SCENARIO 2 — Not implemented due to compilation error (invalid override)

        // SCENARIO 3
        SuperClass3 obj3 = new SubClass3();
        try {
            obj3.read3();
        } catch (IOException e) {
            System.out.println("Caught IOException in Scenario 3: " + e);
        }

        // SCENARIO 4
        SuperClass4 obj4 = new SubClass4();
        try {
            obj4.read4();
        } catch (IOException e) {
            System.out.println("Caught IOException in Scenario 4: " + e);
        }

        // SCENARIO 5
        SuperClass5 obj5 = new SubClass5();
        obj5.doSomething();  // No need to catch unchecked

        // SCENARIO 6 — Not implemented due to compilation error (invalid override)

        // SCENARIO 7
        SuperClass7 obj7 = new SubClass7();
        obj7.doSomething2();

        // SCENARIO 8 — Not implemented due to compilation error (invalid override)

        // SCENARIO 9
        SuperClass9 obj9 = new SubClass9();
        obj9.execute();

        // SCENARIO 10
        SuperClass10 obj10 = new SubClass10();
        obj10.action();

        // Example 11 (Same unchecked)
        SuperClass obj11 = new SubClass();
        obj11.doSomething();

        // Example 2 (Different unchecked)
        SuperClass11 obj11b = new SubClass11();
        obj11b.doSomething1();

        // Example 3 (Parent has unchecked, child throws nothing)
        SuperClass12 obj12 = new SubClass12();
        obj12.doSomething2();

        // Example 4 (Parent throws nothing, child throws unchecked)
        SuperClass13 obj13 = new SubClass13();
        obj13.process();

    }
}
/*✅ Short Answer:
----------------
No, there are no restrictions at all.
In method overriding, unchecked exceptions (i.e., subclasses of RuntimeException) are not checked by the compiler, so:
The hierarchy does not matter.
You can add, remove, or change any unchecked exception in the subclass.
You can throw different, broader, or unrelated unchecked exceptions — all are allowed.

✅ Why?
----------
Java only enforces exception rules for checked exceptions.
Since unchecked exceptions are not subject to compile-time checking, the compiler doesn't care whether:
------
The subclass adds more,
Removes them,
Changes them,
Or replaces them with unrelated ones.
-------------------------------------------------------------------------------------------------------------------------------------------------
✔ Valid — Unchecked exception allowed even if parent has none.
------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
🧠 Summary:
Condition	                          Valid?	                                  Why
Parent throws unchecked,              child throws same	                          ✅	Unchecked allowed
Parent throws unchecked,              child throws different unchecked	          ✅	Hierarchy doesn’t matter
Parent throws unchecked,              child throws no exception	                  ✅	Removing unchecked is fine
Parent throws nothing,                child throws unchecked	                  ✅	Adding unchecked is allowed
---------------------------------------------------------------------------------------------------------------------------------------------------------------------
✅ Conclusion:
There are no restrictions on unchecked exceptions (RuntimeException and its subclasses) in method overriding
— hierarchy doesn’t matter, and compiler doesn't check them.

*/