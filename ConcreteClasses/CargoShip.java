package Project.ConcreteClasses;

import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;
import Project.Exceptions.OverloadException;
import Project.Vehicle.WaterVehicle;
import Project.interfaces.CargoCarrier;
import Project.interfaces.FuelConsumable;
import Project.interfaces.Maintainable;

public class CargoShip extends WaterVehicle implements CargoCarrier, Maintainable,FuelConsumable {
    private double fuelLevel;
    private double currentCargo;
    private double cargoCapacity=50000;
    private boolean maintenanceNeeded;
    private boolean hasSail;
        protected double currentmileage;

    public CargoShip(String id, String model, double maxSpeed,double currenmileage, boolean hasSail) throws InvalidOperationException {
        super(id, model, maxSpeed, currenmileage,hasSail);
        this.currentCargo = 0;
        this.maintenanceNeeded = false;
        this.fuelLevel = 0;
        this.hasSail = hasSail;
         this.currentmileage = currenmileage;
    }

    public boolean hasSail(){
        return hasSail;
    }
    public void sethasSail(boolean hasSail){
        this.hasSail =hasSail;
    }
    //<---------move calcluclate---------------->
 public double calculateFuelEfficiency(){
    if(gethasSail()==false){
        return 4.0;
    }
    return 0;   
    }

    public void move(double distance) throws InvalidOperationException, InsufficientFuelException{
        if(distance<0) throw new InvalidOperationException("distance can not be neg");
        if(gethasSail()==false && consumeFuel(distance)==0){
           throw new InsufficientFuelException("not enough fuel to move");
        }
    
        addMileage(distance);
        System.out.println("cargo moved");
        
    }
//------fuelconsumable--------->

    public void refuel(double amount)throws InvalidOperationException{
         if(amount<0)throw new InvalidOperationException("amount can not be neg or zero");
        if(gethasSail()==false){
         fuelLevel = fuelLevel+amount;
         System.out.println(amount+" amount of fuel is added");}
    }
    public double getFuelLevel(){
        return fuelLevel;
    }
    public double consumeFuel(double distance)throws InvalidOperationException,InsufficientFuelException{
         if(distance<0) throw new InvalidOperationException("distance can not be neg");
        if(gethasSail()==false){                  /// fuel kitna consume hoga 
         double fuel= distance/calculateFuelEfficiency();            // h=how much fuel required
         if(fuel<=fuelLevel){                                       ///  fuel level jyada hua req se tbhi if
                fuelLevel-=fuel;
                return fuel;
         }
         else{
           throw new InsufficientFuelException("not enough fuel to move");

         }
        }
         return 0;

    }

//<--------------------maintainable----------------->
  public void scheduleMaintenance(){
            maintenanceNeeded = true;
            System.out.println("maintenance needed");
    }
    public boolean needsMaintenance(){
        boolean x = maintenanceNeeded || getCurrentMileage()>10000;
        return x;

    }
    public void performMaintenance(){
        maintenanceNeeded = false;
            System.out.println("cargo is ready as it is serviced");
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
        return "CargoShip --> ID = " + getId() + " model = "+ getmodel() + " maxSpeed = " + getmaxSpeed() + " mileage = " + getCurrentMileage() +
        " hasSail = " + gethasSail() + 
          " cargo Capacity = " + getCargoCapacity() + " current cargo = "  + getCurrentCargo();

    }

    
}
