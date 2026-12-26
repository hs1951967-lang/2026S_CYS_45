interface Animal
{
    void Dog();
    void Cat();
}

interface Zoo
{
    void place();
}

abstract class child implements Animal,Zoo
{
    public void Dog(){
        System.out.println("Bowwww Bowww");
    }
    public void Cat(){
        System.out.println("Meow Meow");
    }
    public void place(){
        System.out.println("Lahore Lahore ay");
    }
    abstract void Display();
}
class fi extends child
{
    void Display(){
        System.out.println("Welcome to zoo");
    }
}
public class Task3 {
    public static void main(String[] args) {
        fi f = new fi();
        f.Display();
        f.place();
        f.Cat();
        f.Dog();
    }
}
