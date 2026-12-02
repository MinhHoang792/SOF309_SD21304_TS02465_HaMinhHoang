
package controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest2 {

    private final ProductController controller =
            new ProductController();

    @Test
    void testAddProductSuccess() {
        assertTrue(
            controller.addProduct("Milk Tea", 30000)
        );
    }

    @ParameterizedTest
    @CsvSource({
        "Milk Tea, 10000",
        "Green Tea, 20000",
        "Chocolate Tea, 30000"
    })
    void testAddProductWithValidData(
            String name, double price) {

        assertTrue(controller.addProduct(name, price));
    }

    @ParameterizedTest
    @CsvSource({
        "'', 20000",
        "Milk Tea, 0",
        "Milk Tea, -10000"
    })
    void testAddProductWithInvalidData(
            String name, double price) {

        assertThrows(
            IllegalArgumentException.class,
            () -> controller.addProduct(name, price)
        );
    }

    @Test
    void testProductNameNull() {
        assertThrows(
            IllegalArgumentException.class,
            () -> controller.addProduct(null, 20000)
        );
    }
}
