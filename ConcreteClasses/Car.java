package Project.ConcreteClasses;

import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;
import Project.Exceptions.OverloadException;
import Project.Vehicle.LandVehicle;
import Project.interfaces.FuelConsumable;
import Project.interfaces.Maintainable;
import Project.interfaces.PassengerCarrier;

public class Car extends LandVehicle implements FuelConsumable, PassengerCarrier, Maintainable{
    private double fuelLevel;
    private int passengerCapacity=5;
    private int currentPassengers;
    private boolean maintenanceNeeded;
    protected double currentmileage;

    public Car(String id, String model, double maxSpeed, double currentmileage,int numWheels) throws InvalidOperationException {
        super(id, model, maxSpeed,currentmileage, numWheels);
        this.fuelLevel = 0;
        // this.currentPassengers = currentPassengers;
        this.maintenanceNeeded = false;
        // this.passengerCapacity = passengerCapacity;
         this.currentmileage = currentmileage;
        
    }
    public void setcurrentPassengers(int count){
        this.currentPassengers = count;
    }
    public void setPassengerCapacity(int count){
        this.passengerCapacity = count;
    }


    //<-----------landvehicle---------------->
    public double calculateFuelEfficiency(){
        return 15.0;
    }

    public void move(double distance)throws InvalidOperationException , InsufficientFuelException{
     if(distance<0) throw new InvalidOperationException("distance can not be neg");
        double fuel= distance/calculateFuelEfficiency();
        if(fuelLevel < fuel){
            throw new InsufficientFuelException("not enough fuel to move");
           
        }
        fuelLevel = fuelLevel-fuel;
        addMileage(distance);
        System.out.println("car moved");
        
    }
     public double estimateJourneyTime(double distance){
        double basetime = distance/getmaxSpeed();
        return basetime*1.1;
    }

    //<--------------fuel consumable--------------->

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

    //<----------------passenger carrier ----------------->


     public void boardPassengers(int count) throws InvalidOperationException,OverloadException{
             if(count<0) throw new InvalidOperationException("passenger can not be neg");

             if(count+currentPassengers<=passengerCapacity){
                currentPassengers+=count;
                System.out.println(count+" number of passenger boarded");
             }
             else{
                //<----throws error --->
              throw new OverloadException(count+" number of passenger cannot board");
        
             }
     }
    public void disembarkPassengers(int count) throws InvalidOperationException{
        if(count<0) throw new InvalidOperationException("passenger can not be neg");
        if(count<=currentPassengers){
            currentPassengers-=count;
            System.out.println(count+ " passenger are diembark");
        }
        else{
            throw new InvalidOperationException("passenger can less");
            //<-------throws error ------------>>
        }

    }
    public int getPassengerCapacity(){
        return passengerCapacity;
    }
    public int getCurrentPassengers(){
        return currentPassengers;
    }


    ///<------------------maintainable----------------->>>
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
        System.out.println("car is ready as it is serviced");
    }

      @Override
        public String toString(){
        return "Car --> ID = " + getId() + " model = "+ getmodel() + " maxSpeed = " + getmaxSpeed() + " mileage = " + getCurrentMileage() +
        " numwheels = " + getNumWheels() + " Passenger Capacity = " + getPassengerCapacity() + " current passenger = "  + getCurrentPassengers() ;
          

    }

    




}


    

