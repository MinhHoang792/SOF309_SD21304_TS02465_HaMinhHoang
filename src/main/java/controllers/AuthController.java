
package controllers;

public class AuthController {

    public boolean login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Username cannot be empty"
            );
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Password cannot be empty"
            );
        }

        if (username.equals("admin")
                && password.equals("123456")) {
            return true;
        }

        return false;
    }
}
