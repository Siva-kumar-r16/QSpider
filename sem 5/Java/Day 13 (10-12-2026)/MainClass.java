package pec.sem_5.day13;

public class MainClass {
    public static void main(String[] args) {
        ParkingSlot bike = new BikeSlot(1, "TN01AB1234");
        bike.displayDetails();
        bike.calculateCharge(3);

        System.out.println("================================");
        
        ParkingSlot car = new CarSlot(2, "TN02CD5678");
        car.displayDetails();
        car.calculateCharge(2);
    }
}