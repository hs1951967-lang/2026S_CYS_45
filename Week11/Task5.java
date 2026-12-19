abstract class User {
    String name;
    String email;

    abstract void login();
}

class Product {
    String productName;
    double price;
}

class Customer extends User {
    String customerId;
    Product p;
    void login() {
        System.out.println(name + " logged in with " + email);
    }

    void purchaseProduct() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Customer Email: " + email);
        System.out.println("Product: " + p.productName);
        System.out.println("Price: " + p.price);
        System.out.println(name+" purchased product "+p.productName+" successfully!");

    }
}

public class Task5 {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.productName = "Mobile";
        p1.price = 1500;
        Customer c = new Customer();
        c.name = "Hamza";
        c.email = "hamza@gmail.com";
        c.customerId = "C101";
        c.p= p1;
        c.login();
        c.purchaseProduct();
    }
}