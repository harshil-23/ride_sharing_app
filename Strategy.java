package ride_sharing_app;

interface Strategy{

    double addOn();
}

class StandardFare implements Strategy{

    public double addOn(){
        return 0.0;
    }
}

class LuxuryFare implements Strategy{

    public double addOn(){
        return 2.0;
    }
}

class SharedFare implements Strategy{

    public double addOn(){
        return -2.0;
    }
} 
