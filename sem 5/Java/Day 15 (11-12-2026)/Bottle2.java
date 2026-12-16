package pec.sem_5.day15;

public class Bottle2 {
    int qt;
    double price;

    Bottle2(int qt, double price) {
        this.qt = qt;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        Bottle2 t = (Bottle2) obj; 
        return this.qt == t.qt && this.price == t.price;
    }

    public static void main(String[] args) {
        Bottle2 b1 = new Bottle2(2, 200.00);
        Bottle2 b2 = new Bottle2(2, 200.00);

        System.out.println(b1.equals(b2));
        System.out.println(b1 == b2);      
    }
}
