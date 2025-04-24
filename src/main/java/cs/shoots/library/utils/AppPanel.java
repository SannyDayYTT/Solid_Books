package cs.shoots.library.utils;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AppController;

import javax.swing.*;

public abstract class AppPanel extends JPanel {

    public void onCreate(AppContext context) {
    }

    public void onDestroy(AppContext context) {
        // Override this method to add custom cleanup logic
    }

    public <T extends AppController> T getController(String controller) {
        //noinspection unchecked
        return (T) getContext().getController(controller);
    }

    public AppContext getContext() {
        return AppContext.getContext();
    }


}
