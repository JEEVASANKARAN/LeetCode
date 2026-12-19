class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for(String k : words){
            sb.append(k);

            if(s.equals(sb.toString())) return true;
        }

        return false;
    }
}