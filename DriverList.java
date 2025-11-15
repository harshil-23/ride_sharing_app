package ride_sharing_app;

import java.util.List;
import java.util.ArrayList;

class DriverList{

    
    private List <Driver> driverList;
    
    public DriverList(){
        this.driverList = new ArrayList<>();
    }
    
    public void addDriver(Driver driver){
        driverList.add(driver);
    }
    
    public List<Driver> getDriverList() {
        return driverList;
    }
    

}
