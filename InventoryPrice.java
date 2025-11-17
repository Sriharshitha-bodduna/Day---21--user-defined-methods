package com.codegnan.oopexamples;

import java.util.*;

public class InventoryPrice {

    // Static method to compute total price of array
    public static int computeTotal(int[] arr) {
        if (arr == null || arr.length == 0) return 0;

        int sum = 0;

        for (int price : arr) {
            if (price < 0) return 0;
            sum += price;
        }

        // If total exceeds 10000, validation rule → return 0
        if (sum > 10000) {
            return 0;
        }

        return sum;
    }

    // Non-static method to update price based on category
    public int updatePrice(int price, String category) {
        if (price < 0 || category == null) return 0;

        double updated = price;

        if (category.equalsIgnoreCase("electronics")) {
            updated = price * 1.1;
        } else if (category.equalsIgnoreCase("appliances")) {
            updated = price * 1.2;
        } else {
            return 0;  // invalid category
        }

        // Cap at 10000
        if (updated > 10000) {
            updated = 10000;
        }

        return (int) updated;  // rounded down
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();        // array size
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = sc.nextInt();    // item to update
        String category = sc.next(); // electronics/appliances

        // call static method
        int total = computeTotal(arr);

        // call instance method
        InventoryPrice obj = new InventoryPrice();
        int updated = obj.updatePrice(arr[index], category);

        // output both values
        System.out.println(total + " " + updated);
    }
}

