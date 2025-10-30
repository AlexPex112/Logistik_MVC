
package com.logistics;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            Model model = new Model("inventory.csv");
            View view = new View();
            new Controller(model, view);
            view.setVisible(true);
        });
    }
}
