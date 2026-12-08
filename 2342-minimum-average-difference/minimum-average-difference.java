class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length == 1) return 0;
        int n = nums.length;

        long tSum = 0;

        for(long i : nums) tSum += i;

        long lSum = 0;
        long min = Long.MAX_VALUE;
        int res = 0;

        for(int i = 0; i < n; i++){

            lSum += nums[i];

            long lAvg = lSum / (i + 1);

            long rAvg = 0;

            if(i != n - 1){
                long rSum = tSum - lSum;
                rAvg = rSum / (n - i - 1);
            }

            long curr = Math.abs(lAvg - rAvg);

            if(curr < min){
                min = curr;
                res = i;
            }
        }

        return res;
    }
}