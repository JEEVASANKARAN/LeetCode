class Solution {

    int count = -1;
    List<List<Integer>> data = new ArrayList<>();
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    public int[][] findFarmland(int[][] land) {

        int n = land.length;
        int m = land[0].length;
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(land[i][j] == 1 && !visited[i][j]){
                    count++;
                    data.add(new ArrayList<>());
                    data.get(count).add(i);
                    data.get(count).add(j);
                    dfs(i, j, n, m, land, visited);
                }
            }
        }

        if(count == -1) return new int[0][0];

        int[][] res = new int[data.size()][4];
        for(int i = 0; i < data.size(); i++){
            for(int j = 0; j < 4; j++){
                res[i][j] = data.get(i).get(j);
            }
        }

        return res;
    }

    public void dfs(int r, int c, int n, int m, int[][] grid, boolean[][] visited){
        visited[r][c] = true;

        boolean isRight = (r == n -1) || (grid[r + 1][c] == 0);
        boolean isBottom = (c == m - 1) || (grid[r][c + 1] == 0);

        if(isRight && isBottom){
            data.get(count).add(r);
            data.get(count).add(c);
            return;
        }

        for(int[] direction : directions){
            int nr = r + direction[0];
            int nc = c + direction[1];

            if(nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1 && !visited[nr][nc]){
                dfs(nr, nc, n, m, grid, visited);
            }
        }
    }
}