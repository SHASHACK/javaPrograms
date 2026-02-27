package practice;

import java.util.*;

public class HousesAndHeaters {

    public static void main(String[] args) {

        // Large example input
        int[] houses = {1, 5, 9, 14, 20, 25, 30, 40};
        int[] heaters = {4, 15, 28};

        HousesAndHeaters obj = new HousesAndHeaters();

        int radius = obj.findRadius(houses, heaters);

        System.out.println("Minimum required radius = " + radius);
    }

    public int findRadius(int[] houses, int[] heaters) {

        // Sort heaters for binary search
        Arrays.sort(heaters);

        int radius = 0;

        for (int house : houses) {

            // Binary search for closest heater
            int idx = Arrays.binarySearch(heaters, house);

            if (idx < 0) {
                idx = -(idx + 1); // insertion point
            }

            int dist1 = idx < heaters.length
                    ? Math.abs(heaters[idx] - house)
                    : Integer.MAX_VALUE;

            int dist2 = idx > 0
                    ? Math.abs(heaters[idx - 1] - house)
                    : Integer.MAX_VALUE;

            int closest = Math.min(dist1, dist2);

            // Update global radius
            radius = Math.max(radius, closest);
        }

        return radius;
    }
}