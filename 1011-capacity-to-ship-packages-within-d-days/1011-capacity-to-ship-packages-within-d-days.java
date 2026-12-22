
class Solution {

    // Function 1: Find maximum weight
    public int maxi(int[] weights) {
        int max = weights[0];

        for (int i = 0; i < weights.length; i++) {
            max = Math.max(max, weights[i]);
        }

        return max;
    }

    // Function 2: Find total weight
    public int sum(int[] weights) {
        int total = 0;

        for (int i = 0; i < weights.length; i++) {
            total += weights[i];
        }

        return total;
    }

    // Function 3: Calculate required days
    public int totalDays(int[] weights, int capacity) {
        int days = 1;
        int load = 0;

        for (int i = 0; i < weights.length; i++) {

            if (load + weights[i] > capacity) {
                days++;
                load = 0;
            }

            load += weights[i];
        }

        return days;
    }

    // Main function
    public int shipWithinDays(int[] weights, int days) {

        int low = maxi(weights);
        int high = sum(weights);
        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int requiredDays = totalDays(weights, mid);

            if (requiredDays <= days) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
