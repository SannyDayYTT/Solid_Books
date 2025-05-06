package cs.shoots.library.view.panels.auth;

import cs.shoots.library.controllers.AuthController;
import cs.shoots.library.utils.interfaces.AppFrame;

public class RegisterPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("name", "Full Name");

        createNormalField("email", "Email");

        createPasswordField("password", "Password");

        createPasswordField("confirm", "Confirm Password", this::register);

        createButton("Register", this::register);

        setFooter("Already have an account?", "Login", "login");
    }

    private void register() {
        final AuthController controller = getController("auth");
        try {
            controller.register(getText("name"), getText("email"), getText("password"), getText("confirm"));
            getContext().switchPanel("home");
            // Handle successful login
        } catch (IllegalStateException e) {
            // Handle login error
            AppFrame.showError(e.getMessage());
        }
    }
}
