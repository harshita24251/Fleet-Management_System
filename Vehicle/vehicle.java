package Project.Vehicle;
import Project.Exceptions.*;

public abstract class vehicle implements Comparable<vehicle> {
    private String id;
    private String model;
    private double maxSpeed;
    private double currentMileage;

   public vehicle(String id,String model,double maxSpeed,double currentMileage) throws InvalidOperationException{
        if(id==null || id.trim().isEmpty()){
            throw new InvalidOperationException("vehicle id can not  be empty / null");
        } 
        if (model == null || model.trim().isEmpty()) {
            throw new InvalidOperationException("Vehicle model cannot be null or empty");
        }
        if (maxSpeed <= 0) {
            throw new InvalidOperationException("Max speed can not be negative");
        }
        if (currentMileage < 0) {
            throw new InvalidOperationException("Current mileage cannot be negative");
        }
        

        this.id = id;
        this.currentMileage = 0;
        this.maxSpeed=maxSpeed;
        this.model=model;
    }
   public abstract void move(double distance) throws InsufficientFuelException, InvalidOperationException;
   public abstract double calculateFuelEfficiency();
   public abstract double estimateJourneyTime(double distance) throws InvalidOperationException;

    void displayInfo(){
        System.out.println("id is: "+ this.id + " model is: "  + this.model + " maxspeed is : "+ this.maxSpeed + " currrentmileage is : "+ this.currentMileage);

    }

    public double getCurrentMileage(){
        return currentMileage;
    }
    public String getId(){
        return id;
    }
   public String getmodel(){
        return model;
    }

   public double getmaxSpeed(){
        return this.maxSpeed;
    }
    public void addMileage(double distance) {
      

        this.currentMileage += distance;
    }


public int compareTo(vehicle other) {
    return Double.compare(this.calculateFuelEfficiency(), other.calculateFuelEfficiency());
}
}
