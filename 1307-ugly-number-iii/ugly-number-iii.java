class Solution {
    int a, b, c;
    long ab, ac, bc, abc;
    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;

        ab = lcm(a, b);
        ac = lcm(a, c);
        bc = lcm(b, c);
        abc = lcm(ab, c);

        long low = 1;
        long high = 2_000_000_000L;

        while(low < high){
            long mid = low + (high - low) / 2;

            if(count(mid) < n) low = mid + 1;
            else high = mid;
        }
        return (int) low;
    }

    public long count(long num){
        return (num / a) + (num / b) + (num / c) - (num / ab) - (num / ac) - (num / bc) + (num / abc);
    }

    public long lcm(long a, long b){
        if(a == 0 || b == 0) return 0;

        return Math.abs(a / gcd(a,b) * b);
    }

    public long gcd(long a, long b){

        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}