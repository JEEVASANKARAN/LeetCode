class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] lit = new int[n + 1];

        for(int i = 0; i < n; i++){
            int v = lights[i];
            if(v > 0){
                lit[Math.max(0, i - v)]++;
                lit[Math.min(n - 1, i + v) + 1]--;
            }
        }
        
        int c = 0, ans = 0;

        for(int i = 0; i < n; i++){

            c += lit[i];
            lit[i] = c;
        }

        for(int i = 0; i < n;){

            if(lit[i] == 0){
                ans++;
                i += 3;
            }
            else{
                i++;
            }
        }

        return ans;
    }
}