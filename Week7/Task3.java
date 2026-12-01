class room
{
    String name;
    public room(String name)
    {
        this.name = name;
    }
}
class house
{
    room r=new room("room1");
    void display()
    {
        System.out.println(r.name);
    }
}

public class Task3
{
    public static void main(String[] args)
    {
        house h=new house();
        h.display();

    }
}