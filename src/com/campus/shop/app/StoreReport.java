// Task 4: move this file to src/com/campus/shop/app/ and set package
package com.campus.shop.app;

// Task 4: import our Date class; keep java.util.Date as full name below
import com.campus.shop.model.Date;

public class StoreReport {
    String storeName;
    // Task 4: saleDay uses com.campus.shop.model.Date
    Date saleDay;                        // OUR Date
    static int reportsPrinted = 0;

    StoreReport(String storeName, Date saleDay) {
        this.storeName = storeName;
        this.saleDay = saleDay;
    }

    void printHeader() {
        System.out.println("=== " + storeName + " (" + saleDay + ") ===");
        reportsPrinted++;
    }

    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    long printedAtMillis() {
        // Task 4: use full name java.util.Date without importing java.util.Date
        return new java.util.Date().getTime();   // Java's Date, full name
    }

    static int getReportsPrinted() {
        return reportsPrinted;
    }
}