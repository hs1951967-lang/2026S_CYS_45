class teacher
{
    String name;

    public teacher(String name)
    {
        this.name = name;
    }
}

class department
{
    teacher t;

    public department(teacher t)
    {
        this.t = t;
    }

    void display()
    {
        System.out.println(t.name);
    }
}

public class Task2
{
    public static void main(String[] args)
    {
        teacher t1=new teacher("Mubashir");
        department d2=new department(t1);
        d2.display();
    }
}