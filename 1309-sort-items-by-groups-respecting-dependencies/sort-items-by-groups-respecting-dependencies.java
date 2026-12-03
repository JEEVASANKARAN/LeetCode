class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int grpId = m;

        for(int i = 0; i < n; i++){
            if(group[i] == -1) group[i] = grpId++;
        }

        Map<Integer, List<Integer>> groupMap = new HashMap<>();
        int[] groupDegree = new int[grpId];

        Map<Integer, List<Integer>> itemMap = new HashMap<>();
        int[] itemDegree = new int[n];

        for(int i = 0; i < n; i++){

            for(int prev : beforeItems.get(i)){
                itemMap.computeIfAbsent(prev, k -> new ArrayList<>()).add(i);
                itemDegree[i]++;

                if(group[prev] != group[i]){
                    groupMap.computeIfAbsent(group[prev], k -> new ArrayList<>()).add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topo(itemMap, itemDegree, n);
        List<Integer> groupOrder = topo(groupMap, groupDegree, grpId);

        if(itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        Map<Integer, List<Integer>> gMap = new HashMap<>();

        for(int item : itemOrder){
            gMap.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] res = new int[n];
        int idx = 0;

        for(int g : groupOrder){
            for(int i : gMap.getOrDefault(g, Collections.emptyList())){
                res[idx++] = i;
            }
        }

        return res;
    }
    public List<Integer> topo(Map<Integer, List<Integer>> graph, int[] indegree, int n){
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            if(indegree[i] == 0) q.add(i); 
        }

        List<Integer> res = new ArrayList<>();

        while(!q.isEmpty()){
            int curr = q.poll();
            res.add(curr);

            for(int neigh : graph.getOrDefault(curr, Collections.emptyList())){
                indegree[neigh]--;

                if(indegree[neigh] == 0) q.add(neigh);
            }
        }

        return res.size() == n ? res : new ArrayList<>();
    }
}