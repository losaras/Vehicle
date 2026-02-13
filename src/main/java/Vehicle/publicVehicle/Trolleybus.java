package Vehicle.publicVehicle;

import Vehicle.Vehicle;

public class Trolleybus extends Vehicle implements PublicVehicle{
    private int maxSpeed;
    private int fareCost;
    private int capasity;

    public Bus(int maxSpeed, int fareCost, int capasity) {
        this.maxSpeed = maxSpeed;
        this.fareCost = fareCost;
        this.capasity = capasity;
    }

    @Override
    public void go() {
        System.out.println("Автобус поехал с остановки");
    }

    @Override
    public int fareCost() {
        return fareCost;
    }

    @Override
    public int capasity() {
        return capasity;
    }
}
