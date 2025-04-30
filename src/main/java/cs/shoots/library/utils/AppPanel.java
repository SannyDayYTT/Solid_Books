package cs.shoots.library.utils;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AppController;

import javax.swing.*;
import java.awt.*;

public abstract class AppPanel extends JPanel {

    private Image backgroundImage;

    public void onCreate(AppContext context) {
    }

    public void onDestroy(AppContext context) {
        // Override this method to add custom cleanup logic
    }

    public void onRebuild(AppContext context) {
        // Override this method to add custom build logic
    }

    public final void rebuild(AppContext context) {
        onRebuild(context);
        revalidate();
        repaint();
    }

    public <T extends AppController> T getController(String controller) {
        //noinspection unchecked
        return getContext().getController(controller);
    }

    public AppContext getContext() {
        return AppContext.getContext();
    }

    public Image getBackgroundImage() {
        return backgroundImage;
    }

    public void setBackgroundImage(Image image) {
        this.backgroundImage = image;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null)
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
    }
}
