class Solution {
    public String decryptMessage(String s) {
        String[] arr = s.split(" ");
        StringBuilder res = new StringBuilder();

        for(int i = 0; i < arr.length; i++){
            res.append(decrypt(arr[i]));
            if(i != arr.length - 1) res.append(" ");
        }

        return res.toString();
    }

    public String decrypt(String s){
        String[] arr = s.split("#");
        int shift = (int) (Long.parseLong(arr[1]) % 26L);

        StringBuilder res = new StringBuilder();

        for(char c : arr[0].toCharArray()){
            char val = (char) (((c - 'a' - shift) % 26 + 26) % 26 + 'a');
            res.append(val);
        }

        return res.toString();
    }
}