class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1) return n;

        long num = 1;
        long count = 0;

        while((num * num) <= (long) n){
            num++;
            count++;
        }

        return (int) count;
    }
}