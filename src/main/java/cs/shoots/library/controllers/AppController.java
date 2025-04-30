package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;

import java.sql.Connection;

public abstract class AppController {

    protected final AppContext appContext;

    public AppController(AppContext context) {
        this.appContext = context;
    }

    public Connection getConnection() {
        return appContext.getDatabase().getConnection();
    }

    public void onClose() {
    }

}
