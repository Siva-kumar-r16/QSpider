package pec.sem_5.day5;

public class Laptop { // Program7
    String color;
    int gen;
    double price;

    public Laptop(int gen) {
        this.gen = gen;
    }

    public Laptop(String color) {
        this.color = color;
    }

    public Laptop(int gen, String color, double price) {
        this.gen = gen;
        this.color = color;
        this.price = price;
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop(12);
        Laptop l2 = new Laptop("Silver");
        Laptop l3 = new Laptop(13, "Black", 65000.0);

        System.out.println("Gen: " + l1.gen);
        System.out.println("Color: " + l2.color);
        System.out.println("Gen: " + l3.gen + ", Color: " + l3.color + ", Price: " + l3.price);
    }
}
