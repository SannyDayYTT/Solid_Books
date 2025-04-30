package cs.shoots.library.utils.interfaces;

import cs.shoots.library.utils.AppPanel;

import javax.swing.*;

public interface AppFrame {

    static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    static void showInfo(String message) {
        JOptionPane.showMessageDialog(null, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    static void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    static void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    int getWidth();

    int getHeight();

    void switchPanel(String panel);

    <T extends AppPanel> T getCurrentPanel();

}
