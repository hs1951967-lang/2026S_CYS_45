package association1;

public class car {
    String car1;
    String car2;
    String car3;
    String car4;

    public car(String car1, String car2, String car3, String car4) {
        this.car1 = car1;
        this.car2 = car2;
        this.car3 = car3;
        this.car4 = car4;
    }

    @Override
    public String toString() {
        return "car{" +
                "car1='" + car1 + '\'' +
                ", car2='" + car2 + '\'' +
                ", car3='" + car3 + '\'' +
                ", car4='" + car4 + '\'' +
                '}';
    }
}
