abstract class A3
{
    abstract void name();
    abstract void age();
}
class B3 extends A3
{
    void name() {
        System.out.println("Hamza Shafiq");
    }
    void age() {
        System.out.println("19");
    }
}
class C3 extends A3
{
    void name() {
        System.out.println("Muhammad Shafiq");
    }
    void age() {
        System.out.println("50");
    }
}
public class Task3
{
    public static void main(String[] args)
    {
        B3 b=new B3();
        C3 c=new C3();
        b.name();
        b.age();
        c.name();
        c.age();
    }
}
