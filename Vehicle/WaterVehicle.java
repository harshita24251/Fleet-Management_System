package Project.Vehicle;

import Project.Exceptions.InvalidOperationException;

public abstract class WaterVehicle extends vehicle{
    private boolean hasSail;

    public boolean gethasSail(){
        return hasSail;
    }
     // Constructor
    public WaterVehicle(String id, String model, double maxSpeed,double currentmileage, boolean hasSail) throws InvalidOperationException{
        super(id, model, maxSpeed,currentmileage); // call Vehicle constructor
        this.hasSail = hasSail;
    }
     public double estimateJourneyTime(double distance) throws InvalidOperationException{
        
        double basetime = distance/getmaxSpeed();
        return basetime*1.15;
    } 
}
