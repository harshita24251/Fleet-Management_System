package Project.ConcreteClasses;

import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;
import Project.Exceptions.OverloadException;
import Project.Vehicle.LandVehicle;
import Project.interfaces.CargoCarrier;
import Project.interfaces.FuelConsumable;
import Project.interfaces.Maintainable;

public class Truck extends LandVehicle implements FuelConsumable, CargoCarrier, Maintainable{
    double fuelLevel;
    private double cargoCapacity  = 5000;
    private double currentCargo;
    boolean maintenanceNeeded;
     protected double currentmileage;

    public Truck(String id, String model, double maxSpeed,double currenmileage,int numWheels) throws InvalidOperationException {
        super(id, model, maxSpeed,currenmileage, numWheels);
        this.fuelLevel = 0;
        this.currentCargo = 0;
        // this.cargoCapacity = cargoCapacity;
        this.maintenanceNeeded = false;
         this.currentmileage = currenmileage;
    }

    //<<----land vehicle ------------>

    public double calculateFuelEfficiency(){
        return 8.0;
    }

    public void move(double distance)throws InvalidOperationException , InsufficientFuelException{
          if(distance<0) throw new InvalidOperationException("distance can not be neg");
        double rfuel = distance/calculateFuelEfficiency();
        if(rfuel>fuelLevel){
            throw new InsufficientFuelException("not enough fuel to move");
        }
        else{
            fuelLevel-=rfuel;
            addMileage(distance);
            System.out.println("truck moved "+distance);
        }
    }

    //<--------fuelconsumable--------->

    public void refuel(double amount) throws InvalidOperationException{
    if(amount<=0)throw new InvalidOperationException("amount can not be neg or zero");
         fuelLevel = fuelLevel+amount;
         System.out.println(amount+" amount of fuel is added");
    }
    public double getFuelLevel(){
        return fuelLevel;
    }
    public double consumeFuel(double distance) throws InvalidOperationException,InsufficientFuelException{                  /// fuel kitna consume hoga 
          if(distance<0) throw new InvalidOperationException("distance can not be neg");
        double fuel= distance/calculateFuelEfficiency();            // h=how much fuel required
         if(fuel<=fuelLevel){                                       ///  fuel level jyada hua req se tbhi if
                fuelLevel-=fuel;
                return fuel;
         }
         else{
             throw new InsufficientFuelException("not enough fuel to move");
            
         }
         

    }

//<--------------------maintainable----------------->
  public void scheduleMaintenance(){
            maintenanceNeeded = true;
            System.out.println("maintenance needed");
    }
    public boolean needsMaintenance(){
        boolean x = maintenanceNeeded || getCurrentMileage()>10000;
        // System.out.println("Truck needs maintenance");
        return x;

    }
    public void performMaintenance(){
        maintenanceNeeded = false;
        System.out.println("Truck is ready as it is serviced");
    }


//<<--------------cargocarrier--------------->

    public void loadCargo(double weight) throws InvalidOperationException, OverloadException{
            if(weight<0) throw new InvalidOperationException("weight can not be neg");

        if(weight+currentCargo<=cargoCapacity){
            currentCargo+=weight;
            System.out.println(weight + " is loaded");
        }
        else{
             throw new OverloadException("over load ");

        }


    }
   public void unloadCargo(double weight)throws InvalidOperationException{
    if(weight<0) throw new InvalidOperationException("weight can not be neg");
              if(weight > currentCargo){
              throw new InvalidOperationException("weight is less in cargo ");
              }
              else{
                currentCargo-=weight;
                System.out.println("unloaded "+weight+" kg");
              }
   }
   public double getCargoCapacity(){
        return cargoCapacity;
   }
  public double getCurrentCargo(){
   return currentCargo;
  }



    public void setcargocapacity(double count){
        this.cargoCapacity = count;
    }
    public void setcurrentcargo(double count){
        this.currentCargo = count;
    }
    @Override
        public String toString(){
        return "Truck --> ID = " + getId() + " model = "+ getmodel() + " maxSpeed = " + getmaxSpeed() + " mileage = " + getCurrentMileage() +
        " numwheels = " + getNumWheels() +  " cargo Capacity = " + getCargoCapacity() + " current cargo = "  + getCurrentCargo() +
        " fuellevel = " + getFuelLevel() + " maintenance needed = " + maintenanceNeeded;
    }





 
    
}
