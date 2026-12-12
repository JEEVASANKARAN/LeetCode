class Solution {
    public long maxProduct(int[] nums) {
        
        long fmax = 0L;
        long smax = 0L;

        for(long i : nums){

            long v = Math.abs(i);

            if(v > fmax){
                smax = fmax;
                fmax = v;
            }
            else if(v > smax && v <= fmax){
                smax =  v;
            }

        }

        return fmax * smax * 100000L;
    }
}