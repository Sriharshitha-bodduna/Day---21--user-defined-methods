package com.codegnan.oopexamples;

import java.util.*;

public class PackageWeight {

    // Static method: sum array (cap at 10000)
    public static int computeTotalWeight(int[] arr) {
        if (arr == null || arr.length == 0) return 0;

        int sum = 0;
        for (int w : arr) {
            if (w < 0) return 0;  // invalid weight
            sum += w;
        }

        if (sum > 10000) sum = 10000;
        return sum;
    }

    // Non-static method: adjust weight based on type
    public int adjustWeight(int weight, String type) {
        if (weight < 0 || type == null) return 0;

        double updated = 0;

        if (type.equalsIgnoreCase("standard")) {
            updated = weight * 1.5;
        } else if (type.equalsIgnoreCase("heavy")) {
            updated = weight * 2.0;
        } else {
            return 0; // invalid type
        }

        // If updated value exceeds 10000, rule says return 0
        if (updated > 10000) return 0;

        return (int) updated; // rounded down
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        String type = sc.next();

        // Call static method
        int totalWeight = computeTotalWeight(arr);

        // Call non-static method
        PackageWeight pw = new PackageWeight();
        int adjustedWeight = pw.adjustWeight(arr[index], type);

        // Output results
        System.out.println(totalWeight + " " + adjustedWeight);
    }
}
