package ride_sharing_app;

class Ride{

    private Customer customer;
    private DriverList driverList;
    private VehicleCategory vehicleCategory;
    private Location destinationLocation;
    private Strategy strategy;
    private boolean rideStatus;
 

    
    public Ride(Customer customer, DriverList drivers, Location destinationLocation, VehicleCategory vehicleCategory, Strategy strategy){
        this.customer = customer;
        this.driverList = drivers;
        this.destinationLocation = destinationLocation;
        this.vehicleCategory = vehicleCategory;
        this.strategy = strategy;
        this.rideStatus = false;
    }

    public Customer getCustomer() {
        return customer;
    }


    public VehicleCategory getVehicleCategory() {
        return vehicleCategory;
    }


    public Location getDestination() {
        return destinationLocation;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public boolean isRideStatus() {
        return rideStatus;
    }

    public DriverList getDriverList() {
        return driverList;
    }

    

}
