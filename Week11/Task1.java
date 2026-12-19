class A
{
    String name="Hamza Shafiq";
//    void abc()
//    {
//        System.out.println("Hamza Shafiq");
//    }
}
class B
{
    A a=new A();
    void display()
    {
//        a=new A();
        System.out.println(a.name);
    }
}
public class Task1
{
    public static void main(String[] args)
    {

        A a1=new A();
        B b=new B();
//        b.a=a1;
        b.display();
    }
}
