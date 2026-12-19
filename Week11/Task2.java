class A1
{
    String name="Hamza Shafiq";
    String Fname="M.Shafiq";
    int roll=45;
    int cnic=12345;
}
class B1 extends A1
{
    void display()
    {
        System.out.println("Hello");
    }
}
public class Task2
{
    public static void main(String[] args)
    {
        B1 b1=new B1();
        System.out.println(b1.name);
        System.out.println(b1.Fname);
        System.out.println(b1.roll);
        System.out.println(b1.cnic);
    }
}
