class Solution {
    public boolean checkString(String s) {
        boolean a=false;
        int l=s.length();
        for(int i=l-1;i>=0;i--){
            if(s.charAt(i)=='b' && a)return false;
            if(s.charAt(i)=='a')a=true;
        }
        return true;
    }
}