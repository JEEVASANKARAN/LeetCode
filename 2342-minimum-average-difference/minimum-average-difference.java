class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length == 1) return 0;
        int n = nums.length;
        long[] addF = new long[n];
        long[] addR = new long[n];
        addF[0] = nums[0];

        for(int i = 1; i < n; i++) addF[i] = nums[i] + addF[i - 1];

        long min = Long.MAX_VALUE;
        int res = 0;

        for(int i = 0; i < n; i++){
            long left = addF[i] / (i + 1);
            long right = i == n - 1 ? 0 : (addF[n - 1] - addF[i]) / (n - i - 1);
            long curr = Math.abs(left - right);

            if(curr < min){
                min = curr;
                res = i;
            }
        }

        return res;
    }
}