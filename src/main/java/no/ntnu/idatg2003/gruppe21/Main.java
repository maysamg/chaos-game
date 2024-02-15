package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.gui.ChaosGameGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // ChaosGameGUI constructor will handle the visibility of the GUI
                new ChaosGameGUI();
            }
        });
    }
}
