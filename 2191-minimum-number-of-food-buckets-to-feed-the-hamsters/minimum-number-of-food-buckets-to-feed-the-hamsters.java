class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0, n = hamsters.length(), i = 0;

        while(i < n){
            if(hamsters.charAt(i) == 'H'){
                if(i < n - 1 && hamsters.charAt(i + 1) == '.'){
                    count++;
                    i += 3;
                }
                else if(i > 0 && hamsters.charAt(i - 1) == '.'){
                    count++;
                    i++;
                }
                else return -1;
            }
            else i++;
        }

        return count;
    }
}