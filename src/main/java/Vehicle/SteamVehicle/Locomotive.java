package Vehicle.SteamVehicle;

import Vehicle.Vehicle;

public class Locomotive extends Vehicle implements SteamVehicle {
    private  int maxSpeed;
    private int length;
    @Override
    public void efficiency() {
        System.out.println("Кпд < 50%");
    }

    @Override
    public void go() {
        System.out.println("Паровоз выехал со станции с максимальной скоростью - " + maxSpeed);
    }
}
