package ride_sharing_app;

class NearestDriverService {

    private DriverList driverList;
    private Driver nearestDriver;
    private Location customerLocation;
    private VehicleCategory vehicleCategory;


    public NearestDriverService(DriverList driverList, Location customerLocation, VehicleCategory vehicleCategory){
        this.driverList = driverList;
        this.customerLocation = customerLocation;
        this.vehicleCategory = vehicleCategory;
        this.nearestDriver = null;
    }

    public Driver getNearestDriver(){
       // DriverList driverList = driverList.getDriverList();
       
       double minDistance = Double.MAX_VALUE;

            for(Driver driver : driverList.getDriverList()){
                Location driverLocation = driver.getLocation();
                double distance = DistanceCalculator.calculateDistance(driverLocation, customerLocation);
                if(distance < minDistance && driver.getDriverStatus() == false && driver.getVehicle().getCategory() == vehicleCategory){
                    minDistance = Math.round(distance);
                    nearestDriver = driver;
                }
            }

        return nearestDriver;  
    }

    public double getDriverDistance(){

        if(nearestDriver != null){
        return Math.round(DistanceCalculator.calculateDistance(customerLocation, nearestDriver.getLocation()));
        }
        else
        return -1;
    }

}
