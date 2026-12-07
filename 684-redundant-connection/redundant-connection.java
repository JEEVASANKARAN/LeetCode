class Solution {
    int[] parent;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];

        for(int i = 1; i <= n; i++) parent[i] = i;

        for(int[] edge : edges){
            int x = find(edge[0]);
            int y = find(edge[1]);

            if(x != y) parent[y] = x;
            else return edge;
        }

        return new int[0];
    }

    public int find(int x){

        if(parent[x] != x) parent[x] = find(parent[x]);

        return parent[x];
    }
}