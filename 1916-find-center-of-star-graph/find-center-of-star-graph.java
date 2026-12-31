class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] indegree = new int[n + 2];

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            indegree[u]++;
            indegree[v]++;

            if(indegree[u] == n) return u;
            if(indegree[v] == n) return v;
        }

        return 0;
    }
}