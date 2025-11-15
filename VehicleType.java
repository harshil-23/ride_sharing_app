package ride_sharing_app;

interface VehicleType{

    String getRegNo();
    String getName();
    double getBaseFare();
    VehicleCategory getCategory();
    
}

class Car implements VehicleType{

    private String car_name;
    private String car_no;
    private double baseFare;

    
    public Car(String car_name, String car_no, double baseFare){
        this.car_name = car_name;
        this.car_no = car_no;
        this.baseFare = baseFare;
    }

    public String getName(){
        return car_name;
    }
    
    public String getRegNo(){
        return car_no;
    }

    public double getBaseFare() {
        return baseFare;
    }
    public VehicleCategory getCategory(){
        return VehicleCategory.CAR;
    }
}

class Bike implements VehicleType{
    
    private String bike_name;
    private String bike_no;
    private double baseFare;

    public Bike(String bike_name, String bike_no, double baseFare){
        this.bike_name = bike_name;
        this.bike_no  = bike_no;
        this.baseFare = baseFare;
    }

    public String getName(){
        return bike_name;
    }

    public String getRegNo(){
        return bike_no;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public VehicleCategory getCategory(){
        return VehicleCategory.BIKE;
    }

}

class Sedan implements VehicleType{

    private String car_name;
    private String car_no;
    private double baseFare;

    public Sedan(String car_name, String car_no, double baseFare){
        this.car_name = car_name;
        this.car_no = car_no;
        this.baseFare = baseFare;
    }

    public String getName(){
        return car_name;
    }

    public String getRegNo(){
        return car_no;
    }

    public double getBaseFare() {
        return baseFare;
    }
    public VehicleCategory getCategory(){
        return VehicleCategory.SEDAN;
    }
}