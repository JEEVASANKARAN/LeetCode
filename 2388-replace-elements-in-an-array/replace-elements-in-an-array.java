class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> hash = new HashMap<>();

        for (int i = 0; i < n; i++)
            hash.put(nums[i], i);

        for (int[] op : operations) {
            int from = op[0];
            int to = op[1];

            int idx = hash.get(from);

            nums[idx] = to;
            hash.put(to, idx);
        }

        return nums;
    }
}