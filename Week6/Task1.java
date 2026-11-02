class student{
    int rollno;
    String name;

    public student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    @Override
    public String toString() {
        return "student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                '}';
    }
}
public class Task1 {
    public static void main(String[] args) {
        student s = new student(12,"Hamza");
        System.out.println(s);
    }
}

