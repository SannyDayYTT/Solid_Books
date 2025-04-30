package cs.shoots.library.ui.panels;

import cs.shoots.library.ui.components.auth.AuthPanel;

public class LoginPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("email", "Email");

        createPasswordField("password", "Password");

        createButton("Login", () -> {
            System.out.println("Name: %s, Email: %s, Password: %s".formatted(
                    getText("email"),
                    getText("password")
            ));
        });

        setFooter("Don't have an account?", "Login", "register");
    }
}
