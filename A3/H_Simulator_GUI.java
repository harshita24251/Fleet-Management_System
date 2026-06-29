package Project.A3;

import Project.ConcreteClasses.*;
import Project.Vehicle.vehicle;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class H_Simulator_GUI extends JFrame {

    
    private JLabel distanceLabel = new JLabel("Distance: 0 km");
    private JCheckBox syncSwitch = new JCheckBox("Use Synchronized Counter");

    private JButton btnStart = new JButton("▶ Start Simulation");
    private JButton btnPause = new JButton("⏸ Pause All");
    private JButton btnResume = new JButton("⏵ Resume All");
    private JButton btnStop = new JButton("⏹ Stop All");


    private final List<vehicle> fleet = new ArrayList<>();
    private final List<Vehi_thread> workers = new ArrayList<>();
    private final List<Vehi_Status_panel> statusCards = new ArrayList<>();


    private Timer visualRefresh;

    public H_Simulator_GUI() {
        super("Highway Fleet Monitor Assignment 3");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(870, 560);
        setLocationRelativeTo(null);

        setupVehicles();
        interfacebuild();


        visualRefresh = new Timer(250,
                e -> distanceLabel.setText("Distance: " + H_Counter.highwayDistance + " km"));
    }

 
    private void setupVehicles() {
        try {
            Car c = new Car("aooo", "Audi", 10, 0, 4);
            c.setcurrentPassengers(2);

            Truck t = new Truck("baooo", "Volvo", 120, 0, 7);
            t.setcurrentcargo(3);

            Bus b = new Bus("caooo", "Mercedes", 60, 0, 8);
            b.setcurrentPassengers(20);
            b.setcurrentcargo(15);

            Airplane ap = new Airplane("daooo", "Boeing", 300, 0, 9);
            ap.setcargocapacity(30);
            ap.setcurrentcargo(10);

            CargoShip cs = new CargoShip("meooo", "BlueWave", 40, 0, false);
            cs.setcurrentcargo(50);

            fleet.add(c); fleet.add(t); fleet.add(b); fleet.add(ap); fleet.add(cs);

        } catch (Exception e) {
            e.printStackTrace();
        }

        
        for (int i = 0; i < fleet.size(); i++) workers.add(null);
    }

  
    private void interfacebuild() {

  
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        distanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        syncSwitch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        topBar.add(distanceLabel);
        topBar.add(syncSwitch);


    
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        for (int i = 0; i < fleet.size(); i++) {
            vehicle v = fleet.get(i);

            Vehi_Status_panel panel = new Vehi_Status_panel(v.getId());
            panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
            listPanel.add(panel);
            listPanel.add(Box.createVerticalStrut(10));

            statusCards.add(panel);

            int idx = i;
            panel.addRefuelListener(() -> { if(workers.get(idx)!=null) workers.get(idx).refuelVehicle(20); });
            panel.addPauseListener(() -> { if(workers.get(idx)!=null) workers.get(idx).pauseThread(); });
            panel.addResumeListener(() -> { if(workers.get(idx)!=null) workers.get(idx).resumeThread(); });
            panel.addStopListener(() -> { if(workers.get(idx)!=null) workers.get(idx).stopThread(); });
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(BorderFactory.createTitledBorder("Fleet Status"));


     
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridBagLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Controls"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        btnStart.setBackground(new Color(65, 100, 70));
        btnStart.setForeground(Color.WHITE);

        btnPause.setBackground(new Color(65, 100, 70));
        btnResume.setBackground(new Color(65, 100, 70));
        btnResume.setForeground(Color.WHITE);
        btnStop.setBackground(new Color(65, 100, 70));
        btnStop.setForeground(Color.WHITE);

        controlPanel.add(btnStart, gbc); gbc.gridy++;
        controlPanel.add(btnPause, gbc); gbc.gridy++;
        controlPanel.add(btnResume, gbc); gbc.gridy++;
        controlPanel.add(btnStop, gbc);


      
        syncSwitch.addActionListener(e -> H_Counter.setUseSync(syncSwitch.isSelected()));

        btnStart.addActionListener(e -> startSimulation());
        btnPause.addActionListener(e -> workers.forEach(w -> { if(w!=null) w.pauseThread(); }));
        btnResume.addActionListener(e -> workers.forEach(w -> { if(w!=null) w.resumeThread(); }));
        btnStop.addActionListener(e -> stopSimulation());


      
        getContentPane().setLayout(new BorderLayout(10, 10));

        getContentPane().add(topBar, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);
        getContentPane().add(controlPanel, BorderLayout.EAST);
    }

    private void startSimulation() {

        H_Counter.reset();
        distanceLabel.setText("Distance : 0 k.m.");

        for (int i = 0; i < fleet.size(); i++) {
            if (workers.get(i) == null || !workers.get(i).isAlive()) {

                Vehi_thread v = new Vehi_thread(fleet.get(i), statusCards.get(i));
                workers.set(i, v);
                v.start();
            } else {
                workers.get(i).resumeThread();
            }
        }

        visualRefresh.start();
    }

    private void stopSimulation() {
        for (Vehi_thread v : workers)
            if (v != null)
                v.stopThread();

        visualRefresh.stop();
    }
}
