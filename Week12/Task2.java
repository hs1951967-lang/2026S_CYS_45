interface A
{
    void login();
    void name();
}
interface C
{
    void fathename();
    void Nananame();
}
abstract class M{
    abstract void hello();
}
class B extends M implements A,C
{
    public void login()
    {
        System.out.println("Welcome.You logged in");
    }
    public void name()
    {
        System.out.println("Hamza Shafiq");
    }
    public void fathename()
    {
        System.out.println("M.Shafiq");
    }
    public void Nananame()
    {
        System.out.println("Haji Rahmat");
    }
    void hello() {
        System.out.println("Hello");
    }
}
class D implements C
{
    public void fathename()
    {
        System.out.println("Muhammad Shafiq");
    }
    public void Nananame()
    {
        System.out.println("Haji Rahmat ul Allah Jutt saheb");
    }
}
public class Task2
{
    public static void main(String[] args)
    {
        B b = new B();
        b.login();
        b.name();
    }
}
