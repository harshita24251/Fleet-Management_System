package Project;
import java.util.Scanner;
// import java.security.spec.ECFieldF2m;
import java.util.List;
import Project.Vehicle.*;
import Project.interfaces.Maintainable;
import Project.ConcreteClasses.*;
import java.util.*; 
// import Project.Exceptions.InvalidOperationException;
import Project.FleetManager.fleetManager;

public class Main{
       
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        fleetManager manager = new fleetManager();

        try{
            Car car = new Car("Aaa","audi",10.0,0.0,5);
            car.setcurrentPassengers(2);
            Truck truck = new Truck("Bbb","boeing",140.8,0.0,7);
            truck.setcurrentcargo(5);

            Bus bus = new Bus("bb","mercedes",50.0,0.0,3);
            bus.setcurrentPassengers(13);
            bus.setcurrentcargo(45);

            Airplane airplane = new Airplane("air","hawai" ,169.0 , 0.0, 6.0);
            airplane.setcargocapacity(18);
            airplane.setcurrentcargo(67);

            CargoShip cargo = new CargoShip("pla", "boo", 5, 0.0, false);
            cargo.setcurrentcargo(15);
            cargo.sethasSail(false);

            // Truck truck = new Truck("t00","volvo",100.9,0.0,4);


            manager.addVehicle(car);
            manager.addVehicle(bus);
            manager.addVehicle(airplane);
            manager.addVehicle(cargo);
            manager.addVehicle(truck);



        }catch(Exception ee){
            System.out.println("error : "+ ee.getMessage());
        }
        // String report = manager.generateReport();
        // System.out.println(report);


        while(true){
            System.out.println("\n<-----FLEET MANAGEMENT MENU----->");
            System.out.println("1. Add Vehicle");
            System.out.println("2. remove Vehicle");
            System.out.println("3. start Vehicle");
            System.out.println("4. refuel all");
           System.out.println("5. perform maintenance");
            System.out.println("6. generate report");
            System.out.println("7. save fleet");
            System.out.println("8. load fleet");
           System.out.println("9. search by type");
            System.out.println("10. list vehicles needing maintenance");
             System.out.println("11. fasest and slowest vehicle");
            System.out.println("12. print unique models");
           System.out.println("13. sort fleet by attribute ");
           
            System.out.println("14. Exit");
            System.out.print("enter your choice: ");
            
            // int choice = -1;
            // if(s.hasNextLine()){
            //     choice = s.nextInt();
            //     s.nextLine();

            // }
            // else{
            //     System.out.println("invalid input..... enter a number:");
            //     s.nextLine();
            //     continue;
            // }
            String line = s.nextLine().trim();  // pura line read karo
       int choice = -1;
try {
    choice = Integer.parseInt(line);  // convert string to int
} catch(NumberFormatException e) {
    System.out.println("Invalid choice, enter a number");
    continue;  
}
        

        try{
            if(choice==1){
                vehicle vehi = null;
                System.out.println("enter type of Vehicle [Car/ Truck/Bus/Airplane/CargoShip]: ");
                String typeV = "";
                boolean valid = false;
                

while (!valid) {
   
    typeV = s.nextLine().trim();

    if (typeV.equals("Car") ||
        typeV.equals("Truck") ||
        typeV.equals("Bus") ||
        typeV.equals("Airplane") ||
        typeV.equals("CargoShip")) {
        valid = true;  
    } else {
       System.out.println("invalid input");
    }
}

                System.out.println("Enter Id: ");
                String id = s.nextLine();
                System.out.println("enter model: ");
                String model = s.nextLine();
                System.out.println("enter max speed: ");
                double maxSpeed = s.nextDouble();
                s.nextLine();
                System.out.println("enter current mileage: ");
                double mileage = s.nextDouble();
                s.nextLine();             // doubt 
                 
                
                switch(typeV){
                    case "Car" ->{
                        System.out.println("enter number of wheels of car: ");
                        int wheels = s.nextInt();
                        s.nextLine();
                        Car car  =new Car(id,model,maxSpeed,mileage,wheels);

                        // System.out.println("enter current passenger: ");
                        // int cap = s.nextInt();
                        // car.setcurrentPassengers(cap);
                        vehi = car;
                    }
                    case "Truck"->{
                        System.out.println("enter number of wheels of truck: ");
                        int wheels = s.nextInt();
                        s.nextLine();
                        Truck truck =new Truck(id,model,maxSpeed,mileage,wheels);
                        // System.out.println("enter current cargo: ");
                        // int capi = s.nextInt();
                        // truck.setcurrentcargo(capi);
                        vehi = truck;
                    }
                    case "Bus"->{
                        System.out.println("enter number of wheels of Bus: ");
                        int wheels = s.nextInt();
                        s.nextLine();
                        Bus bus =new Bus(id,model,maxSpeed,mileage,wheels);
                        // System.out.println("enter current passenger: ");
                        // int cap = s.nextInt();
                        // bus.setcurrentPassengers(cap);
                        //  System.out.println("enter current cargo: ");
                        // int capi = s.nextInt();
                        // bus.setcurrentcargo(capi);

                        vehi = bus;

                    }
                    case "Airplane"->{
                        System.out.println("enter maxaltitude: ");
                        double maxAltitude = s.nextDouble();
                        s.nextLine();
                        Airplane airplane =new Airplane(id,model,maxSpeed,mileage,maxAltitude);
                        // System.out.println("enter current passenger: ");
                        // int cap = s.nextInt();
                        // airplane.setcurrentPassengers(cap);
                        //  System.out.println("enter current cargo: ");
                        // int capi = s.nextInt();
                        // airplane.setcurrentcargo(capi);

                        vehi = airplane;

                    }
                    case "CargoShip"->{
                        System.out.println("does it has sail? (true or false):  ");
                        boolean hasSail = s.nextBoolean();
                        s.nextLine();
                        CargoShip cargo =new CargoShip(id,model,maxSpeed,mileage,hasSail);
                        // System.out.println("enter current cargo: ");
                        // int capi = s.nextInt();
                        // cargo.setcurrentcargo(capi);

                        vehi = cargo;

                    }
                
                default -> System.out.println("invalid vehilce type: ");

                }
                if(vehi!=null){
                    manager.addVehicle(vehi);
                    System.out.println("added successfully!");
                }
            }
            else if(choice==2){
                System.out.println("enter id vehicle to remove that vehivle: ");
                String id = s.nextLine();
                manager.removeVehicle(id);
            }
            else if(choice==3){
                System.out.println("enter distance: ");
                double dis = s.nextDouble();
                s.nextLine();
                manager.startAllJourneys(dis);
            }
            else if(choice==4){
                System.out.println("enter amout to refuel in vehicle: ");
                double a = s.nextDouble();
                s.nextLine();
                manager.refuelALL(a);
            }
            else if(choice==5){
                manager.maintainAll();
            }
            else if(choice==6){
                System.out.println(manager.generateReport());
            }
            else if(choice==7){
                System.out.println("enter filename to save fleet: ");
                String f = s.nextLine();
                manager.saveToFile(f);
            }
            else if(choice ==8){
                System.out.println("enter filename to load fleet: ");
                String f = s.nextLine();
                manager.loadFromfile(f);
            }
            else if(choice ==9){
                System.out.println("enter type of Vehicle [Car/ Truck/Bus/Airplane/CargoShip]: ");
                String name = s.nextLine().trim();
                List<vehicle>ans = manager.searchByType(Class.forName("Project.ConcreteClasses."+name));
                for(int i =0;i<ans.size();i++){
                    System.out.println(ans.get(i));

                }
           
            }
            else if(choice ==10){
                List<vehicle> ans = manager.getVehiclesNeedingMaintenance();
                //  for(int i =0;i<ans.size();i++){
                //     System.out.println(ans.get(i));

                // }
                for(vehicle v : ans){
                    System.out.println(v.getClass().getSimpleName() + " --> ID = " + v.getId() + 
                       " mileage = " + v.getCurrentMileage() + 
                       " maintenance = " + ((Maintainable)v).needsMaintenance());
}
            }
            else if(choice == 11){
                vehicle fast = manager.getFastestVehicle();
                vehicle slow = manager.getSlowestVehicle();
                if(fast!=null){
                System.out.println("fastest vehicle is : " + fast.getmodel() + " (" + fast.getmaxSpeed() + ")");
                System.out.println("slowest vehicle is : " + slow.getmodel() + " (" + slow.getmaxSpeed() + ")");
                }
                else{
                    System.out.println("no vehicles are available");
                }
            }
            else if(choice == 12){
                System.out.println("uniqiue models are : " + manager.getUnique());
            }
            else if(choice == 13){
                System.out.println("sort by (1) model (2) speed (3) efficiency");
                int option = s.nextInt();
                s.nextLine();
                if(option == 1){
                    manager.sortFleetBymodel();
                }
                else if(option == 2){
                    manager.sortFleetbyspeed();

                }
                else if(option == 3){
                    manager.sortFleetByEfficiency();
                }
                else{
                    System.out.println("invalid choice");
                }
              System.out.println("fleet sorted !!");  
            }
                else if(choice == 14){
                    System.out.println("exit:");
                    s.close();
                    return ;
                }
                else{
                    System.out.println("invalid choice: ");

                }
            
        }
        catch(Exception e){
            // throw new InvalidOperationException("enter correct choice: ");
            System.out.println("error: "+e.getMessage());
        }   
    }       
    }
}
