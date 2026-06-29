
package Project.Vehicle;
import Project.Exceptions.*;
public abstract class LandVehicle extends vehicle {
    private int numWheels;

    // Constructor
    public LandVehicle(String id, String model, double maxSpeed, double currentmileage,int numWheels)throws InvalidOperationException {
        super(id, model, maxSpeed ,currentmileage); // call Vehicle constructor
        if(numWheels<0){
            throw new InvalidOperationException("number of wheel cant b neg na");
        }
        this.numWheels = numWheels;
    }

    // Getter
    public int getNumWheels() {
        return numWheels;
    }
     
    public double estimateJourneyTime(double distance) throws InvalidOperationException{
        if(distance<0) throw new InvalidOperationException("dis cant neg");
        double basetime = distance/getmaxSpeed();
        return basetime*1.1;
    }

   public abstract void move(double distance) throws InsufficientFuelException,InvalidOperationException;
   public abstract double calculateFuelEfficiency();

}
