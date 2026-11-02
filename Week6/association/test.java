package association;

public class test {
    public static void main(String[] args) {
        student a = new student("Hamza");
        teacher b = new teacher(a);
//        a.name="Hamza";
        b.display();
    }
}
