package ride_sharing_app;

import java.util.List;
import java.util.ArrayList;

interface Observer{

    void update(String message);
}

class NotificationService{

    private List <Observer> observers;

    public NotificationService(){
        this.observers = new ArrayList<>();
    }
    public void addObserver(Observer observer){
        observers.add(observer);
    }
    public void notify(String message){

        for(Observer observer : observers){
            observer.update(message);
        }
    }
}


