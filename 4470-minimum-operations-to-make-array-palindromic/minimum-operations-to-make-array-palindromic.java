class Solution {
    private Map<Integer, Integer> parent = new HashMap<>();

    private int find(int x) {
        parent.putIfAbsent(x, x);
        if (parent.get(x) != x) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    private boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) {
            return false;
        }
        parent.put(rootX, rootY);
        return true; 
    }

    public int minOperations(int[] nums) {
        int operations = 0;
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            if (union(nums[left], nums[right])) {
                operations++;
            }
            left++;
            right--;
        }

        return operations;
    }
}
