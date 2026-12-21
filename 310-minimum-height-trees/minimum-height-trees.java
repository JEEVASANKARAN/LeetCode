class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        List<Integer> res = new ArrayList<>();

        if(n == 1){
            res.add(0);
            return res;
        }
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int degree[] = new int[n];

        for(int i = 0; i < n; i++) graph.put(i, new ArrayList<>());

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);

            degree[u]++;
            degree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            if(degree[i] == 1) q.add(i);
        }

        int remainingNodes = n;

        while(remainingNodes > 2){
            int size = q.size();

            remainingNodes -= size;

            while(size-- > 0){
                int curr = q.poll();

                for(int neigh : graph.get(curr)){

                    degree[neigh]--;

                    if(degree[neigh] == 1) q.add(neigh);
                }
            }
        }

        while(!q.isEmpty()) res.add(q.poll());

        return res;
    }
}