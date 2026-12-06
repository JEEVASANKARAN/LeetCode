class Solution {
    int[] parent;
    int[] rank;
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        parent = new int[n];
        for(int i = 0; i < n; i++) parent[i] = i;
        rank = new int[n];
        int provinces = n;

        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(isConnected[i][j] == 1 && union(i, j)) provinces--;
            }
        }

        return provinces;
    }

    public boolean union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return false;

        if(rank[rootX] > rank[rootY]) parent[rootY] = rootX;
        else if(rank[rootY] > rank[rootX]) parent[rootX] = rootY;
        else{
            parent[rootY] = rootX;
            rank[rootX]++;
        } 
       return true; 
    }

    public int find(int x){

        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}