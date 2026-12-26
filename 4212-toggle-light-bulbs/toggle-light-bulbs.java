class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] state = new boolean[101];

        for(int i : bulbs){
            state[i] = !state[i];
        }

        List<Integer> res = new ArrayList<>();

        for(int i = 1; i < 101; i++){
            if(state[i]) res.add(i);
        }

        return res;
    }
}