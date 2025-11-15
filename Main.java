package ride_sharing_app;


public class Main{

    public static void main(String[] args) {

       
       Driver ramesh = new Driver("ramesh", new Car("Ertiga", "DL7C4500", 12.0), new Location(29.9898, 77.7064));
       Driver aslam = new Driver("aslam",  new Car("WagonR","DL5CJ3342",10.0), new Location(29.9843,77.7365));

       DriverList driverList = new DriverList();
       driverList.addDriver(ramesh);
       driverList.addDriver(aslam);


       Customer neha = new Customer("Neha", new Location(29.9844, 77.7064));

       Ride ride1 = new Ride(neha, driverList, new Location(30.9855,79.7369), VehicleCategory.CAR, new StandardFare());
       RideService rideService = new RideService(ride1);
       rideService.requestRide();
      rideService.acceptRide();
      rideService.startRide();
      rideService.requestRide();
    //   rideService.endRide();

 
    
    
        
        
    }
}