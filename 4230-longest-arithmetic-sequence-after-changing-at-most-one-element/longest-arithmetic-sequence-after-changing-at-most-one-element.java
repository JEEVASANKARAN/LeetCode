
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] d = new int[n];

        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        Arrays.fill(pref, 2);
        Arrays.fill(suff, 2);

        pref[0] = 1;
        suff[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                suff[i] = suff[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {

            ans = Math.max(ans, pref[i]);
            ans = Math.max(ans, suff[i]);

            if (i > 0) {
                ans = Math.max(ans, pref[i - 1] + 1);
            }

            if (i + 1 < n) {
                ans = Math.max(ans, suff[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    diff /= 2;

                    int len = 3;

                    if (i > 1 && d[i - 1] == diff) {
                        len += pref[i - 1] - 1;
                    }

                    if (i < n - 2 && d[i + 2] == diff) {
                        len += suff[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
