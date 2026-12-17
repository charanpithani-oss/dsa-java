
import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] d = new int[n];

        // Step 1: Calculate differences
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        // Step 2: Build prefix array
        int[] f = new int[n];
        Arrays.fill(f, 2);
        f[0] = 1;

        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                f[i] = f[i - 1] + 1;
            }
        }

        // Step 3: Build suffix array
        int[] g = new int[n];
        Arrays.fill(g, 2);
        g[n - 1] = 1;

        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                g[i] = g[i + 1] + 1;
            }
        }

        // Step 4: Try changing each index
        int ans = 3;

        for (int i = 0; i < n; i++) {

            ans = Math.max(ans, Math.max(f[i], g[i]));

            // Extend left
            if (i > 0) {
                ans = Math.max(ans, f[i - 1] + 1);
            }

            // Extend right
            if (i + 1 < n) {
                ans = Math.max(ans, g[i + 1] + 1);
            }

            // Join left and right
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    diff = diff / 2;

                    int count = 3;

                    if (i > 1 && diff == d[i - 1]) {
                        count += f[i - 1] - 1;
                    }

                    if (i < n - 2 && diff == d[i + 2]) {
                        count += g[i + 1] - 1;
                    }

                    ans = Math.max(ans, count);
                }
            }
        }

        return ans;
    }
}
