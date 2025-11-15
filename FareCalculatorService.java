package ride_sharing_app;

class FareCalculatorService {
    
    private Driver driver;
    private double destinationDistance;
    private Strategy strategy;


    public FareCalculatorService(Driver driver, double destinationDistance, Strategy strategy) {
        this.driver = driver;
        this.destinationDistance = destinationDistance;
        this.strategy = strategy;
    }


    public double fareCalculation(){

        
        double farePrice = destinationDistance * (driver.getVehicle().getBaseFare()+ strategy.addOn());

        return Math.round(farePrice);

    }
}
