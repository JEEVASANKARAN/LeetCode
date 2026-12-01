class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;

        int p2 = 0, p3 = 0, p5 = 0;

        for(int i = 1; i < n; i++){
            long next2= ugly[p2] * 2;
            long next3= ugly[p3] * 3;
            long next5= ugly[p5] * 5;

            long next = Math.min(next2, Math.min(next3, next5));
            ugly[i] = (int) next;

            if(next == next2) p2++;
            if(next == next3) p3++;
            if(next == next5) p5++;
        }

        return ugly[n - 1];
    }
}