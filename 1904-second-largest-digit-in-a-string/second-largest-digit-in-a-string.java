class Solution {
    public int secondHighest(String s) {
        int fMax = -1;
        int sMax = -1;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(Character.isDigit(c)){
                int val = c -'0';

                if(val > fMax){
                    sMax = fMax;
                    fMax = val;
                }

                if(val > sMax && val < fMax){
                    sMax = val;
                }
            }
        }

        if(fMax == -1 || sMax == -1) return -1;

        return sMax;
    }
}