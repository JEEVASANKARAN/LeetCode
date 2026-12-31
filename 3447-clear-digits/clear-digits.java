class Solution {
    public String clearDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()){
            if(Character.isLetter(c)) sb.append(c);
            else sb.deleteCharAt(sb.length() - 1);
        }

        return sb.toString();
    }
}