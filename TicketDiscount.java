package com.codegnan.oopexamples;

import java.util.*;

public class TicketDiscount {

    // Static method to compute total discount
    public static int computeTotalDiscount(int[] prices) {
        if (prices == null || prices.length == 0) return 0;

        int sum = 0;
        for (int p : prices) {
            if (p < 0) return 0; // invalid price
            sum += p;
        }

        int discount = (int)(sum * 0.10); // 10% and rounded down

        // cap at 1000
        if (discount > 1000) discount = 1000;

        return discount;
    }

    // Non-static method to compute discount for a single ticket
    public int computeTicketDiscount(int price, String type) {
        if (price < 0 || type == null) return 0;

        double d = 0;

        if (type.equalsIgnoreCase("early")) {
            d = price * 0.20;
        } else if (type.equalsIgnoreCase("regular")) {
            d = price * 0.05;
        } else {
            return 0; // invalid type
        }

        // cap at 1000
        if (d > 1000) d = 1000;

        return (int) d; // rounded down
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        String type = sc.next();

        // Static method call
        int totalDiscount = computeTotalDiscount(prices);

        // Instance method call
        TicketDiscount td = new TicketDiscount();
        int ticketDiscount = td.computeTicketDiscount(prices[index], type);

        // Output
        System.out.println(totalDiscount + " " + ticketDiscount);
    }
}
