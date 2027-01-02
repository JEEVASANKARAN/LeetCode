class Solution {
    int[] parent;
    String s;
    int[] lastSeen = new int[26];
    int[] ans;
    List<List<Integer>> tree = new ArrayList<>();

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        this.s = s;
        this.parent = parent;
        ans = new int[n];

        Arrays.fill(ans, 1);
        Arrays.fill(lastSeen, -1);

        for(int i = 0; i < n; i++) tree.add(new ArrayList<>());
        for(int i = 1; i < n; i++) tree.get(parent[i]).add(i);

        dfs(0);

        return ans;
    }

    public void dfs(int node){
        int point = s.charAt(node) - 'a';

        int prev = lastSeen[point];
        lastSeen[point] = node;

        for(int child : tree.get(node)) dfs(child);

        lastSeen[point] = prev;

        if(node != 0){
            if(prev != -1) ans[prev] += ans[node];
            else ans[parent[node]] += ans[node];
        } 
    }
}