abstract class A4
{
    abstract void name();
    abstract void age();
    String name;
    String roll;
}
class B4 extends A4
{
    void name() {
        System.out.println("Hamza Shafiq");
    }
    void age() {
        System.out.println("19");
    }
}
class C4 extends A4
{
    void name() {
        System.out.println("Muhammad Shafiq");
    }
    void age() {
        System.out.println("50");
    }
}
public class Task4
{
    public static void main(String[] args)
    {
        B4 b=new B4();
        C4 c=new C4();
        b.name();
        b.age();
        c.name();
        c.age();
    }
}
