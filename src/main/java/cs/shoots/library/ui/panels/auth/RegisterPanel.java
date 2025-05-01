package cs.shoots.library.ui.panels.auth;

public class RegisterPanel extends AuthPanel {


    @Override
    public void onCreateMiddle() {
        createNormalField("name", "Full Name");

        createNormalField("email", "Email");

        createPasswordField("password", "Password");

        createPasswordField("confirm", "Confirm Password");

        createButton("Register", () -> {
            System.out.printf(
                    "Name: %s, Email: %s, Password: %s%n", getText("name"),
                    getText("email"),
                    getText("password")
            );
        });

        setFooter("Already have an account?", "Login", "login");
    }
}
