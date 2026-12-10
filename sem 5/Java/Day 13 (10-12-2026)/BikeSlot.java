package pec.sem_5.day13;

public class BikeSlot extends ParkingSlot {
    BikeSlot(int slotNumber, String vehicleNumber) {
        super(slotNumber, vehicleNumber);
    }

    @Override
    void calculateCharge(int hours) {
        int charge = hours * 10;
        System.out.println("Charge : " + charge);
    }
}
