package pec.sem_5.day13;

public abstract class ParkingSlot {
    int slotNumber;
    String vehicleNumber;

    ParkingSlot(int slotNumber, String vehicleNumber) {
        this.slotNumber = slotNumber;
        this.vehicleNumber = vehicleNumber;
    }

    void displayDetails() {
        System.out.println("Slot Number : " + slotNumber);
        System.out.println("Vehicle Number : " + vehicleNumber);
    }

    abstract void calculateCharge(int hours);
}
