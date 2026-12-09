// Task 3: move this file to src/com/campus/shop/util/ and set package
package com.campus.shop.util;

// Task 3: import Product because withVat uses Product.VAT across packages
import com.campus.shop.model.Product;

// A utility class: only static methods, and nobody can create an object.
public class PriceUtil {
    // Task 3: keep constructor private so nobody can instantiate PriceUtil
    private PriceUtil() { }

    // Task 3: make helper methods public static
    public static double withVat(double price) {
        return price * (1 + Product.VAT);
    }

    public static double applyDiscount(double price, int percent) {
        if (percent < 0 || percent > 100) return price;
        return price * (100 - percent) / 100;
    }

    public static String toBaht(double amount) {
        return String.format("%.2f THB", amount);
    }
}