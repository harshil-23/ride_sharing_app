package ride_sharing_app;

class Location{

    private double latitude;
    private double longitude;

    public Location(double latitude, double longitude){

        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void setLat(double latitude){
        this.latitude = latitude;
    }

    public void setLong(double longitude){
        this.longitude = longitude;
    }

    public double getLat(){
        return latitude;
    }

    public double getLong(){
        return longitude;
    } 
}
