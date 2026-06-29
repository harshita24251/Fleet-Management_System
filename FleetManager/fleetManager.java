package Project.FleetManager;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.*;

import javax.smartcardio.CommandAPDU;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import Project.Vehicle.vehicle;
import Project.interfaces.FuelConsumable;
import Project.interfaces.Maintainable;
import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;
import Project.ConcreteClasses.*;
// import Project.

public class fleetManager {
    private List<vehicle>fleet;
    private Set<String> unique = new HashSet<>();


    public fleetManager(){
        fleet = new ArrayList<>();
    }

    public void addVehicle(vehicle veci) throws InvalidOperationException{
        for(vehicle vehi : fleet){
            if(vehi.getId().equals(veci.getId())){
                throw new InvalidOperationException("this id is already exists");
            }
        }
        fleet.add(veci);
        unique.add(veci.getmodel());    
    }

    public void removeVehicle(String Id) throws InvalidOperationException{
        for(int i = 0;i<fleet.size();i++){
            if(fleet.get(i).getId().equals(Id)){
                fleet.remove(fleet.get(i));
                return;
            }

        }
        throw new InvalidOperationException("this id is not existed in..");

    }

    public void startAllJourneys(double distance) throws InvalidOperationException, InsufficientFuelException{
        for(vehicle vehi : fleet){
            try{
                vehi.move(distance);
            }
            catch(InsufficientFuelException e){
              System.out.println("error : "+ vehi.getClass().getSimpleName()+ " not enough fuel");
        }
        catch(InvalidOperationException e){
            System.out.println("error: "+e.getMessage());
        }
        // throw new InsufficientFuelException (vehi.getClass().getSimpleName() + " not enough fuel to move " +distance );
    }
   
}
    //instanceof checks if an object implements an interface or is a subclass.
    public void maintainAll(){
        for(int i = 0;i<fleet.size();i++){
            if(fleet.get(i) instanceof Maintainable){
                Maintainable ve = (Maintainable)fleet.get(i);
                if(ve.needsMaintenance()==true){
                    ve.performMaintenance();
                }
            }
        }

    }

    public List<vehicle> searchByType(Class<?> type){

        List<vehicle> ans = new ArrayList<>();
        for(int i = 0;i<fleet.size();i++){
            if(type.isInstance(fleet.get(i))){    //// checks if  fleet.get(i) is of the given type
                ans.add(fleet.get(i));   
            }
        } 
        return ans;

    }

   public void sortFleetByEfficiency(){
        Collections.sort(fleet);
   }
   public List<vehicle> getVehiclesNeedingMaintenance(){
    List<vehicle> ans = new ArrayList<>();
    for(int i =0;i<fleet.size();i++){
        if(fleet.get(i) instanceof Maintainable){
            Maintainable vehi = (Maintainable)fleet.get(i);
            if(vehi.needsMaintenance()){
                ans.add(fleet.get(i));
            }
        }

        
    }
    return ans;
   }

   public double getTotalFuelConsumption(double distance) throws InsufficientFuelException,InvalidOperationException{
    double total = 0.0; 
      if(distance<0) throw new InvalidOperationException("distance can not be neg");

    for(int i =0;i<fleet.size();i++){

        if(fleet.get(i) instanceof FuelConsumable){
            FuelConsumable fff= (FuelConsumable)fleet.get(i);
            total += fff.consumeFuel(distance);
        }
    }
    return total;

   }
   public void refuelALL(double amount ) throws InvalidOperationException{
   for(int i =0;i<fleet.size();i++){
    if(fleet.get(i) instanceof FuelConsumable){
        FuelConsumable ff = (FuelConsumable)fleet.get(i);
        ff.refuel(amount);
    }
   }

   }
   /// new added 
   public Set<String> getUnique(){
    return new TreeSet<>(unique);

   }

   public vehicle getFastestVehicle(){
    if(fleet.isEmpty() == true){
        return null;
    }
    else{
        return Collections.max(fleet , Comparator.comparing(vehicle::getmaxSpeed));
    }
   }
    public vehicle getSlowestVehicle(){
    if(fleet.isEmpty() == true){
        return null;
    }
    else{
        return Collections.min(fleet , Comparator.comparing(vehicle::getmaxSpeed));
    }
   }

   public void sortFleetBymodel(){
    Collections.sort(fleet, Comparator.comparing(vehicle::getmodel));
   }
   public void sortFleetbyspeed(){
    Collections.sort(fleet, Comparator.comparing(vehicle::getmaxSpeed).reversed());
   }


   public String generateReport(){
    String report = "";
    report+=" FLEET REPORT ";
    report+="\n";
    // System.out.println();

    // size of fleet
    report= report+"Total vehicles: "+fleet.size()+"\n";
     // count by typessss
    int cars =0;
    int trucks =0;
    int buses = 0;
    int Airplanes = 0;
    int cargoShips=0;

    for(int i =0;i<fleet.size();i++){
        if(fleet.get(i) instanceof Project.ConcreteClasses.Car){
            cars++;
        }
        else if(fleet.get(i) instanceof Project.ConcreteClasses.Truck){
            trucks++;
        }
        else if(fleet.get(i) instanceof Project.ConcreteClasses.Airplane){
            Airplanes++;
        }
        else if(fleet.get(i) instanceof Project.ConcreteClasses.Bus){
            buses++;
        }
        else if(fleet.get(i) instanceof Project.ConcreteClasses.CargoShip){
            cargoShips++;
        }
    }

    report= report + "number of cars : " + cars + "\n" ;
    report= report + "number of trucks : " + trucks + "\n" ;
    report= report + "number of Buses : " + buses + "\n" ;
    report= report + "number of Airplanes : " + Airplanes+ "\n" ;
    report= report + "number of cargoships : " + cargoShips + "\n" ;

    /// maintenance
    int countMainten = 0;
    for(int i = 0;i<fleet.size();i++){
        if(fleet.get(i) instanceof Maintainable){
            Maintainable vehi = (Maintainable)fleet.get(i);
            if(vehi.needsMaintenance()==true){
                countMainten++;

            }
        }
    }
    report = report + " number of vehicles needed maintenance: " + countMainten + "\n";

    /// total mileage 
    double totalMileage =0.0;
     for(int i = 0;i<fleet.size();i++){
        totalMileage+= fleet.get(i).getCurrentMileage();
     }
     report = report+ "total mileage of fleet in km/h : "+ totalMileage + "\n";
     
     /// effiecinecy 
     
     int count_efficiency = 0;
     double totaleffieciency = 0.0;
     for(int i =0;i<fleet.size();i++){
        try{
            count_efficiency++;
            totaleffieciency+=fleet.get(i).calculateFuelEfficiency();
        }
        catch(Exception e){
        }
     }
     double avgeffi = 0.0;
     if(count_efficiency>0){
        avgeffi = totaleffieciency/count_efficiency;

     }
     else{
        avgeffi = 0;
     }
     report = report + "average fuel effi in km/h : "+ avgeffi +" \n";

     //////new added
    report = report + "unique models in fleet are: " + unique.size() + "\n";
    if(fleet.isEmpty() == false){
        vehicle fast = getFastestVehicle();
        vehicle slow = getSlowestVehicle();
        report = report + "fastest vehicle is : " + fast.getmodel() + " (" + fast.getmaxSpeed() + ")\n";
        report = report + "slowest vehicle is : " + slow.getmodel() + " (" + slow.getmaxSpeed() + ")\n";
    }

    
     return report;
   }



   public void saveToFile(String filename){
      try(PrintWriter writer = new PrintWriter(new File(filename))){
        for(int i = 0;i<fleet.size();i++){
            String ans = "";
            ans = ans+ fleet.get(i).getClass().getSimpleName();
            ans= ans+ ",";
            ans  = ans + fleet.get(i).getId();
            ans= ans+ ",";
            ans = ans + fleet.get(i).getmodel();
            ans= ans+ ",";
            ans = ans + fleet.get(i).getmaxSpeed();
            ans= ans+ ",";
            ans = ans + fleet.get(i).getCurrentMileage();
            ans= ans+ ",";

        if(fleet.get(i) instanceof Car){
            Car cc = (Car)fleet.get(i);
                ans = ans + cc.getNumWheels();
                ans= ans+ ",";
                ans = ans + cc.getPassengerCapacity();
                ans= ans+ ",";   
                ans = ans + cc.getCurrentPassengers();
         }
         else if(fleet.get(i) instanceof Truck){
            Truck tt = (Truck)fleet.get(i);
             ans = ans + tt.getNumWheels();
                ans= ans+ ",";
                ans = ans + tt.getCargoCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentCargo();
         }
        else if(fleet.get(i) instanceof Bus){
            Bus tt = (Bus)fleet.get(i);
                ans = ans + tt.getNumWheels();
                ans= ans+ ",";
                ans = ans + tt.getPassengerCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentPassengers();
                ans= ans+ ",";      
                ans = ans + tt.getCargoCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentCargo();
         }
         else if(fleet.get(i) instanceof Airplane){
            Airplane tt = (Airplane)fleet.get(i);
                ans = ans + tt.getmaxaltitude();
                ans= ans+ ",";  
                ans = ans + tt.getPassengerCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentPassengers();
                ans= ans+ ",";      
                ans = ans + tt.getCargoCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentCargo();
         }
        else if(fleet.get(i) instanceof CargoShip){
            CargoShip tt = (CargoShip)fleet.get(i); 
                 ans = ans + tt.hasSail();
                ans= ans+ ",";    
                ans = ans + tt.getCargoCapacity();
                ans= ans+ ",";   
                ans = ans + tt.getCurrentCargo();
         }


        writer.println(ans);

        }
        System.out.println("fleet save " + filename);



    }
    catch(IOException se){
        System.out.println("error saving file: " + se.getMessage());
    }
   }

   public void loadFromfile(String filename){
      try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
        fleet.clear();
        String ans = "";
        ans = reader.readLine();
        while(ans !=null){
            String[] data = ans.split(",");
            vehicle vehi = createvehicle(data);
            if(vehi!=null){
                fleet.add(vehi);
                 System.out.println("Loaded " + vehi.getClass().getSimpleName() + " mileage = " + vehi.getCurrentMileage());
            }
            ans = reader.readLine();


        }
        System.out.println("fleet loaded from: "+filename);
          }catch(IOException e){
            System.out.println("error loading " + e.getMessage());
          }
         



   }

   public vehicle createvehicle(String[] var){
    String variety = var[0];
    try{

        // car = st st d d int. int int 
        if(variety.equals("Car")){
            Car c = new Car(var[1],var[2],Double.parseDouble(var[3]),
            Double.parseDouble(var[4]),Integer.parseInt(var[5]));
            c.setPassengerCapacity(Integer.parseInt(var[6]));
            c.setcurrentPassengers(Integer.parseInt(var[7]));

            return c;
        
        }
        else if(variety.equals( "Bus")){
            Bus c = new Bus(var[1],var[2],Double.parseDouble(var[3]),
            Double.parseDouble(var[4]),Integer.parseInt(var[5]));
            c.setPassengerCapacity(Integer.parseInt(var[6]));
            c.setcurrentPassengers(Integer.parseInt(var[7]));
            c.setcargocapacity(Double.parseDouble(var[8]));
            c.setcurrentcargo(Double.parseDouble(var[9]));
            return c;
        }
        else if(variety.equals("Truck")){
              Truck c = new Truck(var[1],var[2],Double.parseDouble(var[3]),
            Double.parseDouble(var[4]),Integer.parseInt(var[5]));
                        c.setcargocapacity(Double.parseDouble(var[6]));
            c.setcurrentcargo(Double.parseDouble(var[7]));
            return c;
        }
        else if(variety.equals("Airplane")){
            Airplane c = new Airplane(var[1],var[2],Double.parseDouble(var[3]),
            Double.parseDouble(var[4]),Double.parseDouble(var[5]));
            c.setPassengerCapacity(Integer.parseInt(var[6]));
            c.setcurrentPassengers(Integer.parseInt(var[7]));
            c.setcargocapacity(Double.parseDouble(var[8]));
            c.setcurrentcargo(Double.parseDouble(var[9]));
            return c;
        }
        else if(variety.equals("CargoShip")){
            CargoShip c = new CargoShip(var[1],var[2],Double.parseDouble(var[3]),
            Double.parseDouble(var[4]),Boolean.parseBoolean(var[5]));
            c.setcargocapacity(Double.parseDouble(var[6]));
            c.setcurrentcargo(Double.parseDouble(var[7]));
            return c;
            
        }
        else{
            System.out.println("unknown vehicle type: "+variety);
            return null;
        }
        

    }
    catch(Exception e){
        System.out.println("error : "+e.getMessage());
        return null;
    }


   }
   
}
