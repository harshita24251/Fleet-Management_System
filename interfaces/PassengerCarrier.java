package Project.interfaces;


import Project.Exceptions.InvalidOperationException;
import Project.Exceptions.OverloadException;

public interface PassengerCarrier {
    public void boardPassengers(int count) throws OverloadException,InvalidOperationException;
    public void disembarkPassengers(int count) throws InvalidOperationException;
    public int getPassengerCapacity();
    public int getCurrentPassengers(); 
}
