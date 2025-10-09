package narsing.patil;
class Parent8 {
    private void show() {
        System.out.println("hello parent");

    }
}
class Child8 extends Parent8{

    public void show(){
        System.out.println("hello i am child");
    }
}
public class PrivateMethodOverload {
    public static void main(String[] args) {
        //Parent8 parent8=new Child8();
        //parent8.show();

        Child8 parent8=new Child8();
        parent8.show();


    }
}
