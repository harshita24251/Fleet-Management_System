package Project.A3;
import Project.Vehicle.vehicle;
import Project.interfaces.FuelConsumable;
import Project.Exceptions.InsufficientFuelException;
import Project.Exceptions.InvalidOperationException;

import javax.swing.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class Vehi_thread extends Thread {
    private final vehicle v;
    private final Vehi_Status_panel panel;

    private final AtomicBoolean paused = new AtomicBoolean(false);
    private final AtomicBoolean stopped = new AtomicBoolean(false);
    private final Object pauseLock = new Object();

    public Vehi_thread(vehicle vehii, Vehi_Status_panel Panel) {
        this.v = vehii;
        this.panel = Panel;
        setName("HighwayVehicle- " + v.getId());
    }

    public String getVehicleId() { return v.getId(); }

    public void pauseThread() {
        paused.set(true);
        updatePanel(); // reflect status
    }

    public void resumeThread() {
        paused.set(false);
        synchronized (pauseLock) { pauseLock.notifyAll(); }
        updatePanel();
    }

    public void stopThread() {
        stopped.set(true);
        resumeThread();
    }

    public void refuelVehicle(double amount) {
        if (v instanceof FuelConsumable) {
            FuelConsumable f = (FuelConsumable) v;
            try {
                f.refuel(amount);
            } catch (Exception ignored) {}
        }
     
        resumeThread();
        updatePanel();
    }

    private double getFuelLevelSafe() {
        if (v instanceof FuelConsumable) {
            try {
                return ((FuelConsumable) v).getFuelLevel();
            } catch (Exception e) {
                return 0.0;
            }
        }
        return 0.0; 
    }

    private void updatePanel() {
        SwingUtilities.invokeLater(() -> {
            String curr_status;
            if (stopped.get()) curr_status = "Stopped";
            else if (paused.get()) {
                if (getFuelLevelSafe() <= 0) {
                        curr_status = "OutofFuel (paused)";
                    } else {
                        curr_status = "paused";
                    }
            } else if (getFuelLevelSafe() <= 0) curr_status = "OutofFuel";
            else curr_status = "Running";

            panel.updateStatus((int)v.getCurrentMileage(), getFuelLevelSafe(), curr_status);
        });
    }

    @Override
    public void run() {
        updatePanel();
        while (!stopped.get()) {
         
            if (paused.get()) {
                synchronized (pauseLock) {
                    try { pauseLock.wait(); } catch (InterruptedException ignored) {}
                }
            }
            if (stopped.get()) break;

            try {
                Thread.sleep(1000); 
            } catch (InterruptedException ignored) {
                
            }

            if (stopped.get()) break;
            if (paused.get()) continue;

            
            try {
                v.move(1.0); 
                
                H_Counter.increment();
            } catch (InsufficientFuelException e) {
                
                paused.set(true);
            } catch (InvalidOperationException e) {
                
            } catch (Exception e) {
                
            }

            updatePanel();
        }
        updatePanel();
    }
}
