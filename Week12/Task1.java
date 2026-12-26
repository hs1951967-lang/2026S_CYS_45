abstract class A1
{
    abstract void abc();
    abstract void def();
    void name(){
        System.out.println("Hamza Shafiq");
    };
}
class B1 extends A1
{
    void abc(){
        System.out.println("I am abc.");
    }
    void def(){
        System.out.println("I am def");
    }
}
public class Task1 {
    public static void main(String[] args) {
        B1 b = new B1();
        b.abc();
        b.def();
    }
}
