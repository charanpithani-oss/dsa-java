class Solution {
    public long maxProduct(int[] nums) {

        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;

        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        long abs1 = 0;
        long abs2 = 0;

        for (int num : nums) {

            // Find three largest numbers
            if (num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            }
            else if (num > max2) {
                max3 = max2;
                max2 = num;
            }
            else if (num > max3) {
                max3 = num;
            }

            // Find two smallest numbers
            if (num < min1) {
                min2 = min1;
                min1 = num;
            }
            else if (num < min2) {
                min2 = num;
            }

            // Find two largest absolute values
            long a = Math.abs((long) num);

            if (a > abs1) {
                abs2 = abs1;
                abs1 = a;
            }
            else if (a > abs2) {
                abs2 = a;
            }
        }

        // Maximum product without using replacement
        long p1 = max1 * max2 * max3;
        long p2 = max1 * min1 * min2;

        long originalMax = Math.max(p1, p2);

        // Maximum product using replacement
        long replacedMax = 100000L * abs1 * abs2;

        return Math.max(originalMax, replacedMax);
    }
}