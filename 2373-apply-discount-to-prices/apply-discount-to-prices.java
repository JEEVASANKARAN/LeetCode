class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] arr = sentence.split(" ");
        for(int i = 0; i < arr.length; i++){
            String s = arr[i];
            if(s.charAt(0) == '$' && s.length() > 1 && isValid(s.substring(1))){
                double value = Double.parseDouble(s.substring(1));

                value = value * ((100 - discount) / 100.0);

                arr[i] = "$" + String.format("%.2f", value);
            }
        }
        String res = String.join(" ", arr);

        return res;
    }

    public boolean isValid(String s){
        for(char c : s.toCharArray()){
            if(!Character.isDigit(c)) return false;
        }
        return true;
    }
}