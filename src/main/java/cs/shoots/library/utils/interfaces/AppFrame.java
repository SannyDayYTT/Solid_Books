package cs.shoots.library.utils.interfaces;

import cs.shoots.library.utils.AppPanel;

import javax.swing.*;

public interface AppFrame {

    int getWidth();

    int getHeight();

    void switchPanel(String panel);

    <T extends AppPanel> T getCurrentPanel();

    default void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    default void showInfo(String message) {
        JOptionPane.showMessageDialog(null, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    default void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    default void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

}
