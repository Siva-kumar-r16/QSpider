package pec.sem_5.day15;

import java.util.Objects;

public class Product {
    int productId;
    String productName;
    double price;
    String brand;

    public Product(int productId, String productName, double price, String brand) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Product ID=" + productId + ", Name=" + productName + ", Price=" + price + ", Brand=" + brand;
    }

    @Override
    public boolean equals(Object obj) {
        Product p = (Product) obj;
        return this.productId == p.productId && this.price == p.price && this.productName == p.productName && this.brand == p.brand;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, productName, price, brand);
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 55000.00, "Dell");
        Product p2 = new Product(101, "Laptop", 55000.00, "Dell");
        Product p3 = new Product(102, "Smartphone", 25000.00, "Samsung");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));

        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
        System.out.println(p3.hashCode());
    }
}