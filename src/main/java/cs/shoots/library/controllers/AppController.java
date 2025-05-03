package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;

import java.sql.Connection;

public abstract class AppController {

    protected final AppContext context;

    public AppController(AppContext context) {
        this.context = context;
    }

    protected Connection getConnection() {
        return context.getDatabase().getConnection();
    }

    public void onClose() {
    }

}
