class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Dsu d = new Dsu();
        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(grid[i][j] == '1'){
                    int id = i * m + j;
                    d.addLand(id);

                    for(int[] direction : directions){
                        int nr = i + direction[0];
                        int nc = j + direction[1];
                        int nid = nr * m + nc;

                        if(nr >= 0 && nr < n && nc >= 0 && nc < m && d.isLand(nid)) d.union(id, nid);
                    }
                }
            }
        }

        return d.count;
    }

    static class Dsu{
        Map<Integer, Integer> parent = new HashMap<>();
        Map<Integer, Integer> size = new HashMap<>();
        int count = 0;

        public int find(int x){

            if(parent.get(x) != x){
                parent.put(x, find(parent.get(x)));
            }

            return parent.get(x);
        }

        public boolean union(int x, int y){
            x = find(x);
            y = find(y);

            if(x == y) return false;

            if(size.get(x) > size.get(y)){
                parent.put(y, x);
                size.put(x, size.get(x) + size.get(y));
            }else{
                parent.put(x, y);
                size.put(y, size.get(x) + size.get(y));
            }

            count--;
            return true;
        }

        boolean isLand(int x){
            return parent.containsKey(x);
        }

        void addLand(int x){
            if(isLand(x)) return;

            parent.put(x, x);
            size.put(x, 1);
            count++;
        }
    }
}