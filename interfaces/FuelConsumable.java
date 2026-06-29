package Project.interfaces;

// import java.security.InvalidAlgorithmParameterException;

import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;

public interface FuelConsumable {
    public void refuel(double amount) throws InvalidOperationException;
    public double getFuelLevel();
    public double consumeFuel(double distance)  throws InvalidOperationException, InsufficientFuelException;
}

