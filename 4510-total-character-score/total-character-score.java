class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];

        for(char c : word.toCharArray()){
            freq[c - 'a']++;
        }
        
        int count = 0;

        for(int i = 0; i < chars.length(); i++){
            char c = chars.charAt(i);
            
            if(freq[c - 'a'] < limits[i]){
                 count += freq[c - 'a'];
            }
            else{
                count += limits[i];
            }
        }

        return count;
    }
}