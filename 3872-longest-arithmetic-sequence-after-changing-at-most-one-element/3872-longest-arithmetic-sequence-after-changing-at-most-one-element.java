
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] l = new int[n];
        int[] r = new int[n];

        l[0] = 1;
        r[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            l[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                l[i] = l[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            r[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                r[i] = r[i + 1] + 1;
            }
        }

        int ans = Math.max(l[n - 2], r[1]) + 1;

        for (int i = 1; i < n - 1; i++) {

            int cur = Math.max(l[i - 1], r[i + 1]) + 1;

            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                diff /= 2;

                int a = 1, b = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {
                    a = l[i - 1];
                }

                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == diff) {
                    b = r[i + 1];
                }

                cur = Math.max(cur, a + b + 1);
            }

            ans = Math.max(ans, cur);
        }

        return ans;
    }
}
