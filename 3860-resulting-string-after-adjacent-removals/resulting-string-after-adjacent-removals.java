class Solution {
    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();

        for(char c : s.toCharArray()){
            int len = res.length();

            if(len > 0 && isAdjacent(res.charAt(len - 1), c)) res.deleteCharAt(len - 1);

            else res.append(c);
        }

        return res.toString();
    }

    public boolean isAdjacent(char a, char b){
        int diff = Math.abs(a - b);

        return diff == 1 || diff == 25;
    }
}