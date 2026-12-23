class Solution {
    public long appealSum(String s) {
        int n = s.length();
        if(n == 1) return 1;

        Map<Character, Integer> map = new HashMap<>();
        long res = 0, curr = 0;

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);

            curr += (i - map.getOrDefault(c, -1));

            res += curr;

            map.put(c, i);
        }

        return res;
    }
}