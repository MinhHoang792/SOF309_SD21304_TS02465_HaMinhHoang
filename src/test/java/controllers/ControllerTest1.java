package controllers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest1 {

    private final AuthController controller =
            new AuthController();

    @Test
    void testLoginSuccess() {
        assertTrue(controller.login("admin", "123456"));
    }

    @ParameterizedTest
    @CsvSource({
        "user1, wrongpass",
        "admin, wrongpass",
        "user2, 123456"
    })
    void testLoginFailed(String username, String password) {
        assertFalse(controller.login(username, password));
    }
    @Test
    void testUsernameEmpty() {
        assertThrows(
            IllegalArgumentException.class,
            () -> controller.login("", "123456")
        );
    }

    @Test
    void testPasswordEmpty() {
        assertThrows(
            IllegalArgumentException.class,
            () -> controller.login("admin", "")
        );
    }
}
