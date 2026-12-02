
package controllers;

public class ProductController {

    public boolean addProduct(String name, double price) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Product name cannot be empty"
            );
        }

        if (price <= 0 || Double.isNaN(price)
                || Double.isInfinite(price)) {
            throw new IllegalArgumentException(
                "Product price must be greater than zero"
            );
        }

        return true;
    }
}
