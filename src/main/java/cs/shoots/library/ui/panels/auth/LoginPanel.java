package cs.shoots.library.ui.panels.auth;

import cs.shoots.library.controllers.AuthController;
import cs.shoots.library.utils.interfaces.AppFrame;

public class LoginPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("email", "Email");
        createPasswordField("password", "Password", this::login);
        createButton("Login", this::login);
        setFooter("Don't have an account?", "Register", "register");
    }

    private void login() {
        final AuthController controller = getController("auth");
        try {
            controller.login(getText("email"), getText("password"));
            getContext().switchPanel("home");
            // Handle successful login
        } catch (IllegalStateException e) {
            // Handle login error
            AppFrame.showError(e.getMessage());
        }
    }
}
