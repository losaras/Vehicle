package Vehicle.WarVehicle;

import Vehicle.Vehicle;

public class Tank extends Vehicle implements WarVehicle {
    private int maxSpeed;
    private int firePower;


    public Tank(int maxSpeed, int firePower) {
        this.maxSpeed = maxSpeed;
        this.firePower = firePower;
    }

    @Override
    public void go() {
        System.out.println("Танк выехал с базы с максимальной скоростью - " + maxSpeed);
    }

    @Override
    public int firePower() {
        return firePower;
    }
}
