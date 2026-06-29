
package Project.A3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Vehi_Status_panel extends JPanel {
    private final JLabel labelid = new JLabel();
    private final JLabel labelmileage = new JLabel();
    private final JLabel labelfuel = new JLabel();
    private final JLabel labelstatus = new JLabel();
    private final JButton refuelButton = new JButton("Refuel +20");
    private final JButton pauseButton = new JButton("Pause");
    private final JButton resumeButton = new JButton("Resume");
    private final JButton stopButton = new JButton("Stop");

    public Vehi_Status_panel(String id) {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createTitledBorder("Vehicle: " + id));
        labelid.setText("ID : " + id);
        labelmileage.setText("mileage: 0");
        labelfuel.setText("fuel: N/A");
        labelstatus.setText("status: Ready");

        GridBagConstraints gb = new GridBagConstraints();
        gb.insets = new Insets(3,3,3,3);
        gb.gridx = 0; 
        gb.gridy = 0; 
        add(labelid, gb);
        gb.gridy = 1; 
        gb.gridx = 0; 
        add(labelmileage, gb);
        gb.gridx = 0; 
        gb.gridy = 2; 
        add(labelfuel, gb);
        gb.gridx = 0; 
        gb.gridy = 3; 
        add(labelstatus, gb);
        gb.gridx = 0; 
        gb.gridy = 4; 
        add(refuelButton, gb);

        JPanel bbtmp = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        bbtmp.add(pauseButton); bbtmp.add(resumeButton); bbtmp.add(stopButton);
        gb.gridx = 0; gb.gridy = 5; add(bbtmp, gb);

    
        resumeButton.setEnabled(false);
    }

 
    public void addRefuelListener(Runnable r) {
     refuelButton.addActionListener((ActionEvent e) -> r.run()); 
    }
    public void addPauseListener(Runnable r){
      pauseButton.addActionListener((ActionEvent e) -> r.run()); 
    }
    public void addResumeListener(Runnable r) {
    resumeButton.addActionListener((ActionEvent e) -> r.run());
 }
    public void addStopListener(Runnable r) { 

        stopButton.addActionListener((ActionEvent e) -> r.run()); 
    }

    public void updateStatus(int mileage, double fuel, String status) {
        labelmileage.setText("mileage : " + mileage);
        
        labelstatus.setText("status: " + status);
labelfuel.setText(String.format("Fuel: %.1f", fuel));
        boolean runn = status.equals("running");
        pauseButton.setEnabled(runn);
        resumeButton.setEnabled(!runn && !status.equals("stopped"));
    }
}
