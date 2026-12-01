class book
{
    String name;

    public book(String name) {
        this.name = name;
    }
    void show()
    {
        System.out.println("Hamza");
    }
}
class libaray
{

    book b;

    public libaray(book b) {
        this.b = b;
    }

    void display()
    {
        System.out.println(b.name);
    }

    void abcd()
    {
        System.out.println("2026S_CYS_45");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        book b1 = new book("OOP");
        libaray b2 = new libaray(b1);
        b2.display();
        b1.show();
        b2.abcd();
    }
}