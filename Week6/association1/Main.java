package association1;

public class Main {
    public static void main(String[] args) {
        car a = new car("Toyota", "Honda", "BMW", "Supraaaaaaaaaaaaaaaaa");
        brand b = new brand(a);
        b.display();
    }
}