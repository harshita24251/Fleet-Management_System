
package Project.A3;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            H_Simulator_GUI gui = new H_Simulator_GUI();
            gui.setVisible(true);
        });
    }
}
