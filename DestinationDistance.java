package ride_sharing_app;

public class DestinationDistance {
    
    private Location customerLocation;
    private Location destination;

    public DestinationDistance(Location customerLocation, Location destination){
        this.customerLocation = customerLocation;
        this.destination = destination;
    }

    public double getDestinationDistance(){

       double distance  = DistanceCalculator.calculateDistance(customerLocation, destination);

       return Math.round(distance);

    }
}
