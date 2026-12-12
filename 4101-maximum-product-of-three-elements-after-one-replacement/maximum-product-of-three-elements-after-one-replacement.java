class Solution {
    public long maxProduct(int[] nums) {
        long pmax = (long) Math.pow(10, 5);
        long nmax = (long) Math.pow(-10, 5);

        long fmax = 0;
        long smax = 0;

        for(long i : nums){

            if(Math.abs(i) > Math.abs(fmax)){
                smax = fmax;
                fmax = i;
            }
            else if(Math.abs(i) > Math.abs(smax) && Math.abs(i) <= Math.abs(fmax)){
                smax =  i;
            }

        }
        
        if((long) fmax * smax < 0) return (long) fmax * smax *  nmax;

        return fmax * smax * pmax;
    }
}