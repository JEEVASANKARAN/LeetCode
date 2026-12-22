class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        int count = 0;

        for(char c : s.toCharArray()){
            if(freq[c - 'a'] == 0) count++;
            freq[c - 'a']++;
        }

        if(count <= k) return 0;

        Arrays.sort(freq);
        int res = 0;
        k = count - k;

        for(int i = 0; i < 26; i++){
            if(freq[i] == 0) continue;

            res += freq[i];
            k--;
            if(k == 0) break;
        }

        return res;
    }
}