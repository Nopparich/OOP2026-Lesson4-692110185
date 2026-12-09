// Task 5: move this file to src/com/campus/shop/app/ and use package & imports
package com.campus.shop.app;

// Task 5: import each model/util class one per line
import com.campus.shop.model.Product;
import com.campus.shop.model.Shop;
import com.campus.shop.model.Date;
import com.campus.shop.util.PriceUtil;

// Task 5: import static methods from PriceUtil
import static com.campus.shop.util.PriceUtil.toBaht;
import static com.campus.shop.util.PriceUtil.withVat;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", 250.0, 3, "Bags");

        System.out.println("Products created: " + Product.getTotalProducts());
        // Task 5: call toBaht and withVat directly without PriceUtil.
        System.out.println("Pen with VAT: " + toBaht(withVat(15.0)));
        System.out.println("Bag 20% off: " + PriceUtil.toBaht(PriceUtil.applyDiscount(250.0, 20)));
        System.out.print("Cheaper: ");
        Product.cheaper(p1, p2).printInfo();

        Shop s = new Shop("Campus Store");
        s.addProduct(p1);
        s.addProduct(p2);
        s.addProduct(p3);
        s.printSummary();

        StoreReport r = new StoreReport("Campus Store", new Date(7, 12, 2026));
        r.printHeader();
        r.printFooter();
    }
}