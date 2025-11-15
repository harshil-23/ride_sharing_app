package ride_sharing_app;

class RideService{

    private Ride ride;
    private NearestDriverService nearestDriverService;
    private FareCalculatorService fareCalculatorService;
    private NotificationService notificationService;
    private Driver assignedDriver;
    private Driver driver;

    public RideService(Ride ride){
        this.ride = ride;
        notificationService = new NotificationService();
    }
    
    public void requestRide(){

        nearestDriverService = new NearestDriverService(ride.getDriverList(), ride.getCustomer().getLocation(), ride.getVehicleCategory());
        Driver nearestDriver  = nearestDriverService.getNearestDriver();
        try {
            assignDriver(nearestDriver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to assign driver", e);
        }

        assignedDriver.getDetails();
        System.out.println(nearestDriverService.getDriverDistance()+" kms away") ;
        System.out.println("fare price: " + getFarePrice());
        System.out.println("Destination is " + getDestinationDistance() + " kms away");

    }

    private void assignDriver(Driver driver) throws Exception{
        if(driver!= null){
            assignedDriver = driver;
        }
        else
        throw new Exception("Cannot assign null driver");

    }

    private double getFarePrice(){
        fareCalculatorService = new FareCalculatorService(assignedDriver, getDestinationDistance(), ride.getStrategy());
        return fareCalculatorService.fareCalculation();
    }

    public void acceptRide(){
        this.driver = assignedDriver;
        setNotification(ride.getCustomer(), driver);
        sendNotification("driver reaching pickup point");
    }
    

    private double getDestinationDistance(){

        DestinationDistance destinationDistance = new DestinationDistance(ride.getCustomer().getLocation(), ride.getDestination());
        double distance = destinationDistance.getDestinationDistance();
        return distance;
    }
    
    public void startRide(){

        driver.setBooked(true);

        sendNotification("Ride started");

    }

    public void endRide(){

        driver.setBooked(false);
        sendNotification("ride ended");
        
    }
    
    private void setNotification(Observer customer, Observer driver){
        
        notificationService.addObserver(customer);
        notificationService.addObserver(driver);
    }

    private void sendNotification(String message){

        notificationService.notify(message);
    }



    
}
