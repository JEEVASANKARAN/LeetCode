class Solution {
    class Dsu{
        int extra;
        int[] parent;
        int[] size;
        int remaining;

        public Dsu(int n){
            parent = new int[n];
            size = new int[n];
            remaining = n - 1;
            extra = 0;

            for(int i = 0; i < n; i++){
                parent[i] = i;
                size[i] = 0;
            }
        }

        public int find(int x){

            if(parent[x] != x){
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        public void union(int x, int y){
            x = find(x);
            y = find(y);

            if(x == y){
                extra++;
                return;
            }

            if(size[y] > size[x]){
                int temp = x;
                x = y;
                y = temp;
            }

            parent[y] = x;
            size[x] += size[y];
            remaining--;
        }
    }

    public int makeConnected(int n, int[][] connections) {
        Dsu d = new Dsu(n);
        for(int[] con : connections){

            d.union(con[0], con[1]);
        }

        if(d.remaining <= d.extra) return d.remaining;

        return -1;
    }
}