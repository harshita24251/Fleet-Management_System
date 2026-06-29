package Project.interfaces;

import Project.Exceptions.InvalidOperationException;
import Project.Exceptions.OverloadException;

public interface CargoCarrier {
  public void loadCargo(double weight) throws OverloadException,InvalidOperationException;
  public void unloadCargo(double weight) throws InvalidOperationException;
  public double getCargoCapacity();
  public double getCurrentCargo();
}
