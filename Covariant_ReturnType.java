package narsing.patil;
/*Covariant return type
-------------------------------------
1.method should have the same return type or covariant return type or subtype
that means the child method have the same or subtype of the return type of the parent class return type
2.invoke parent overridden method using super: we can call parent class method in the overriding method using the super keyword
Note: use  super.methodName() to call the parent version
-------------------------------------------------------------------------
3. we cannot override the constructor as the parent and child class can never have the a constructor with the same name
i.e constructor name must always be the same as the class name

*/
class Superclass{
    public Object method(){
        System.out.println("superclass object return");
        return new Object();
    }
    void show(){
        System.out.println("super show method");
    }
}
class Subclass extends Superclass{
    public String method(){
        System.out.println("subclass string return");
        return "hello narsing";
    }

    @Override
    void show() {
        super.show();
        System.out.println("subclass show,method");
    }
}
public class Covariant_ReturnType {
    public static void main(String[] args) {
       Superclass s1=new Superclass();
       s1.method();

       Subclass s2=new Subclass();
       s2.method();

       System.out.println("parent reference child object-----------------------------------------------------------------------");
       Superclass s3=new Subclass();
       s3.method();
       s3.show();



    }
}

package narsing.patil;
/*Covariant return type
-------------------------------------
1.method should have the same return type or covariant return type or subtype
that means the child method have the same or subtype of the return type of the parent class return type
2.invoke parent overridden method using super: we can call parent class method in the overriding method using the super keyword
Note: use  super.methodName() to call the parent version
-------------------------------------------------------------------------
3. we cannot override the constructor as the parent and child class can never have the a constructor with the same name
i.e constructor name must always be the same as the class name

*/
class Superclass{
    public Object method(){
        System.out.println("superclass object return");
        return new Object();
    }
    void show(){
        System.out.println("super show method");
    }
}
class Subclass extends Superclass{
    public String method(){
        System.out.println("subclass string return");
        return "hello narsing";
    }

    @Override
    void show() {
        super.show();
        System.out.println("subclass show,method");
    }
}
public class Covariant_ReturnType {
    public static void main(String[] args) {
       Superclass s1=new Superclass();
       s1.method();

       Subclass s2=new Subclass();
       s2.method();

       System.out.println("parent reference child object-----------------------------------------------------------------------");
       Superclass s3=new Subclass();
       s3.method();
       s3.show();



    }
}
