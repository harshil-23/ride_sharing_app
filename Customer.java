package ride_sharing_app;

class Customer implements Observer{

    private String name;
    private Location location;
    

    public Customer(String name, Location location){
        this.name = name;
        this.location = location;
     
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public void update(String message){
        System.out.println(message);
    }
    
}
