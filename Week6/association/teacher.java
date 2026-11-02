package association;

public class teacher {
    student s;

    public teacher(student s) {
        this.s = s;
    }

    void display() {
        System.out.println(s);
    }
}
