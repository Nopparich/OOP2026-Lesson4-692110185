// Task 1: move this file to src/com/campus/shop/model/ and set package
package com.campus.shop.model;

public class Shop {
    String name;
    Product[] items;
    int count;

    // Task 2: make constructor public so other packages (such as app) can create Shop
    public Shop(String name) {
        this.name = name;
        this.items = new Product[5];
        this.count = 0;
    }

    // Task 2: make addProduct public so Main in app package can add products
    public boolean addProduct(Product p) {
        if (count >= items.length) {
            return false;
        }
        items[count] = p;
        count++;
        return true;
    }

    double totalStockValue() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += items[i].totalValue();
        }
        return sum;
    }

    Product findByCode(String code) {
        for (int i = 0; i < count; i++) {
            if (items[i].code.equals(code)) {
                return items[i];
            }
        }
        return null;
    }

    void printAll() {
        for (int i = 0; i < count; i++) {
            items[i].printInfo();
        }
    }

    // Task 2: make printSummary public so Main in app package can call it
    public void printSummary() {
        System.out.println("Shop: " + name + " (" + count + " products)");
        System.out.println("Total stock value: " + totalStockValue() + " THB");
    }
}