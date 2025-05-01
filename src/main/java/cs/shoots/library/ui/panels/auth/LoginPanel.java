package cs.shoots.library.ui.panels.auth;

public class LoginPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("email", "Email");

        createPasswordField("password", "Password");

        createButton("Login", () -> {
            System.out.printf(
                    "Email: %s, Password: %s%n", getText("email"),
                    getText("password")
            );
        });

        setFooter("Don't have an account?", "Register", "register");
    }
}
