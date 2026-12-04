class Solution {

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            union(parent, rank, p.get(0), p.get(1));
        }

        Map<Integer, int[]> freq = new HashMap<>();

        // Build frequency arrays for each component
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            freq.computeIfAbsent(root, k -> new int[26])
                [s.charAt(i) - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        int[] next = new int[n];

        // Reconstruct the smallest string
        for (int i = 0; i < n; i++) {

            int root = find(parent, i);
            int[] count = freq.get(root);

            while (next[i] < 26 && count[next[i]] == 0) {
                next[i]++;
            }

            result.append((char) ('a' + next[i]));
            count[next[i]]--;
        }

        return result.toString();
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int x, int y) {

        int px = find(parent, x);
        int py = find(parent, y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}