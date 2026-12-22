
class Solution {

    public long f(int mid, int[] piles) {
        long total = 0;

        for (int a = 0; a < piles.length; a++) {
            total += (piles[a] + (long)mid - 1) / mid;
        }

        return total;
    }

    public int maxi(int[] arr) {
        int m = arr[0];

        for (int a = 0; a < arr.length; a++) {
            m = Math.max(arr[a], m);
        }

        return m;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = maxi(piles);
        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long total = f(mid, piles);

            if (total <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
