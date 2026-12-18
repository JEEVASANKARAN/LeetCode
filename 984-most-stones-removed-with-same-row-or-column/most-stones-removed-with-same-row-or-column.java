class Solution {
    Map<Integer, Integer> parent = new HashMap<>();
    Map<Integer,Integer> size = new HashMap<>();
    int roots = 0;

    boolean isPresent(int x){
        return parent.containsKey(x);
    }

    void add(int x){

        if(isPresent(x)){
            return;
        }

        parent.put(x, x);
        size.put(x, 1);
        roots++;
    }
    int find(int x){

        if(!parent.get(x).equals(x)) parent.put(x, find(parent.get(x)));

        return parent.get(x);
    }

    void union(int x, int y){

        x = find(x);
        y = find(y);

        if(x == y) return;

        if(size.get(y) > size.get(x)){
            int temp = x;
            x = y;
            y = temp;
        }

        parent.put(y, x);
        size.put(x, size.get(x) + size.get(y));
        roots--;
    }

    public int removeStones(int[][] stones) {
        
        for(int[] stone : stones){

            int r = stone[0];
            int c = - stone[1] - 1;

            if(!isPresent(r)) add(r);
            if(!isPresent(c)) add(c);

            union(r, c);
        }

        return stones.length - roots;
    }
}