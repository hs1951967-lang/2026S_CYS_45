import java.util.Scanner;

class Customer{
    int ID;
    String name;

    public Customer(int ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "ID=" + ID +
                ", name='" + name + '\'' +
                '}';
    }
}
class Products{
    int pID;
    String pName;
    double pPrice;
    int pQuantity;
    public Products(int pID, String pName, double pPrice, int pQuantity) {
        this.pID = pID;
        this.pName = pName;
        this.pPrice = pPrice;
        this.pQuantity = pQuantity;
    }

    @Override
    public String toString() {
        return "Products{" +
                "pID=" + pID +
                ", pName='" + pName + '\'' +
                ", pPrice=" + pPrice +
                ", pQuantity=" + pQuantity +
                '}';
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Customer ID: ");
        int customerID = input.nextInt();
        System.out.print("Enter Customer Name: ");
        String customerName = input.next();

        Customer c1=new Customer(customerID,customerName);
        System.out.print("Enter ProductId: ");
        int productID = input.nextInt();
        System.out.print("Enter ProductName: ");
        String productName = input.next();
        System.out.print("Enter ProductPrice: ");
        double productPrice = input.nextDouble();
        System.out.print("Enter ProductQuantity: ");
        int productQuantity = input.nextInt();
        Products p1 =new Products(productID,productName,productPrice,productQuantity);

        System.out.println("....Customers Details....");
        System.out.println(c1);
        System.out.println("....Products Details....");
        System.out.println(p1);
        System.out.println("Total price:"+p1.pPrice*p1.pQuantity);


    }
}