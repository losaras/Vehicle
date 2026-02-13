package Vehicle.WarVehicle;

import Vehicle.*;


public class FlyFighter extends Vehicle implements WarVehicle, FlyVehicle {
    private int maxSpeed;
    private int firePower;
    private int fuelAmount;
    private int fuelСonsumption;

    public FlyFighter(int maxSpeed, int firePower, int fuelAmount, int fuelСonsumption) {
        this.maxSpeed = maxSpeed;
        this.firePower = firePower;
        this.fuelAmount = fuelAmount;
        this.fuelСonsumption = fuelСonsumption;
    }

    @Override
    public void go() {
        System.out.println("Истребитель вылетел с базы с максимальной скоростью - " + maxSpeed);
    }

    @Override
    public int firePower() {
        return firePower;
    }

    @Override
    public void timeFly() {
        System.out.println("В пути может провести " + (fuelAmount/ fuelСonsumption) + " минут");
    }
}
