package cs.shoots.library.ui.panels.auth;

import cs.shoots.library.controllers.AuthController;
import cs.shoots.library.enums.UserType;
import cs.shoots.library.models.users.User;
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
            final User user = controller.login(getText("email"), getText("password"));
            if (user != null) {
                System.out.println(user.getType());
                if (user.getType() == UserType.LIBRARIAN) {
                    // Set the screen to contributors panel
                    getContext().switchPanel("admin");
                } else {
                    // Set the screen to payment panel
                    getContext().switchPanel("home");
                }
            }

            // Handle successful login
        } catch (IllegalStateException e) {
            // Handle login error
            AppFrame.showError(e.getMessage());
        }
    }
}
