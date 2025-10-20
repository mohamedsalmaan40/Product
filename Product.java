import java.util.Scanner;

public class Product {


    String id;
    String name;
    double price;
    double discount;


    public Product(String p_id, String p_name, double p_price, double p_discount) {
        id = p_id;
        name = p_name;
        price = p_price;
        discount = p_discount;
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }


    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }


    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        double vat = afterDiscount * 0.05; // 5% VAT
        return afterDiscount + vat;
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter discount for Fan (%): ");
        double fanDiscount = input.nextDouble();

        System.out.print("Enter discount for Laptop (%): ");
        double laptopDiscount = input.nextDouble();

        System.out.println();


        Product fan = new Product("P001", "Fan", 100.0, fanDiscount);
        Product laptop = new Product("P002", "Laptop", 1000.0, laptopDiscount);


        System.out.println("=== Product 1: " + fan.getName() + " ===");
        System.out.println("Original Price: $" + fan.getPrice());
        System.out.println("Price After " + fan.getDiscount() + "% Discount: $" + fan.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + fan.finalPrice());
        System.out.println("--------------------------------------------");


        System.out.println("=== Product 2: " + laptop.getName() + " ===");
        System.out.println("Original Price: $" + laptop.getPrice());
        System.out.println("Price After " + laptop.getDiscount() + "% Discount: $" + laptop.priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + laptop.finalPrice());
        System.out.println("--------------------------------------------");

    }
}
