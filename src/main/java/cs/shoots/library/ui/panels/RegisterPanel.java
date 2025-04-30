package cs.shoots.library.ui.panels;

import cs.shoots.library.ui.components.auth.AuthPanel;

public class RegisterPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("name", "Full Name");

        createNormalField("email", "Email");

        createPasswordField("password", "Password");

        createPasswordField("confirm", "Confirm Password");

        createButton("Register", () -> {
            System.out.println("Name: %s, Email: %s, Password: %s".formatted(
                    getText("name"),
                    getText("email"),
                    getText("password")
            ));
        });

        setFooter("Already have an account?", "Login", "login");
    }
}
