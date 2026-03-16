// ============================================================
// FILE: src/Main.java
// LAYER: Application Entry Point
// PURPOSE: The starting point of the entire application.
//          It launches the LoginFrame on the Event Dispatch
//          Thread (EDT), which is the correct Swing practice.
// ============================================================

import ui.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // SwingUtilities.invokeLater ensures the GUI is created
        // on the Event Dispatch Thread — required for thread safety
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();   // Launch the login window
        });
    }
}
