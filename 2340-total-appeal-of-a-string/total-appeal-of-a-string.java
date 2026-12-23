class Solution {
    public long appealSum(String s) {
        int n = s.length();
        if(n == 1) return 1;

        int[] last = new int[26];
        Arrays.fill(last, -1);
        
        long res = 0;

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);

            last[c - 'a'] = i;

            for(int j = 0; j < 26; j++){
                res += (last[j] + 1);
            }
        }

        return res;
    }
}