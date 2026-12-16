class Solution {
    public long minimumPerimeter(long neededApples) {
        long low = 1;
        long high = (long) Math.cbrt(neededApples / 4.0) + 1;

        while (low < high) {
            long mid = low + (high - low) / 2;
            long totalApples = 2 * mid * (mid + 1) * (2 * mid + 1);

            if (totalApples >= neededApples) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return 8 * low;
    }
}