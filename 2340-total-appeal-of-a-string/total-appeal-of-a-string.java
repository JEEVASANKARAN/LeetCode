class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long curr = 0, res = 0;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            curr += (i - last[c - 'a']);
            res += curr;

            last[c - 'a'] = i;
        }

        return res;
    }
}