// Task 1: move this file to src/com/campus/shop/model/ and set package
package com.campus.shop.model;

// Our own simple date class. Java also has a class called Date (java.util.Date).
public class Date {
    int day;
    int month;
    int year;

    // Task 2: make constructor public so other packages (such as app) can use it
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String toString() {
        return day + "/" + month + "/" + year;
    }
}