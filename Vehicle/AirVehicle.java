package Project.Vehicle;

import Project.Exceptions.InvalidOperationException;
// import Project.Exceptions.OverloadException;

public abstract class AirVehicle extends vehicle{
    private double maxAltitude;

    public double getmaxaltitude(){
        return maxAltitude;
    }
    
    public AirVehicle(String id, String model, double maxSpeed,double currentmileage, double maxAltitude) throws InvalidOperationException{
        super(id, model, maxSpeed,currentmileage); // call Vehicle constructor
        if(maxAltitude<0){
            throw new InvalidOperationException("maxAltitude cant be negative");
        }
        this.maxAltitude = maxAltitude;
    }
    public double estimateJourneyTime(double distance) throws InvalidOperationException{
        if(distance<0){
            throw new InvalidOperationException("dis cant neg");
        }

        double basetime = distance/getmaxSpeed();
        return basetime*0.95;
    }
    
 
}
