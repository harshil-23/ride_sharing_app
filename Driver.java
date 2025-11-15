package ride_sharing_app;

class Driver implements Observer {

    private String driver_name;
    private VehicleType vehicleType;
    private Location location;
    private boolean booked;

    public Driver(String user_name, VehicleType vehicleType, Location location) {
        this.driver_name = user_name;
        this.vehicleType = vehicleType;
        this.location = location;
        this.booked = false;
    }

    public String getDriver_name() {
        return driver_name;
    }

    public VehicleType getVehicle() {
        return vehicleType;
    }

    public Location getLocation() {
        return location;
    }

    public boolean getDriverStatus() {
        return booked;
    }

    public void update(String message) {
        System.out.println(message);
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public void getDetails() {
        System.out.println("Name: " + driver_name);
        System.out.println("Vehicle:" + vehicleType.getCategory() + ",Name:" + vehicleType.getName() + ",Reg.No:"
                + vehicleType.getRegNo() + ",Base Fare:" + vehicleType.getBaseFare() + "/km" + ",Booked Status:" + booked);
    }

}
