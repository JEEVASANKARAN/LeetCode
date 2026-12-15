class Solution {
    public String replaceDigits(String s) {
        if(s.length() == 1) return s;
        char[] arr = s.toCharArray();

        for(int i = 0; i < arr.length; i++){
            if(Character.isDigit(arr[i])){
                arr[i] = shift(arr[i - 1], arr[i]);
            }
        }

        return new String(arr);
    }

    char shift(char c, int x){

        x = x - '0';

        return (char) (c + x);
    }
}