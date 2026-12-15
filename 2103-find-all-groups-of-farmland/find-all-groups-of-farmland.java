class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        List<int[]> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(land[i][j] == 1){
                    list.add(dfs(i, j, n, m, land));
                }
            }
        }

        int[][] res = new int[list.size()][];

        for(int i = 0; i < list.size(); i++){
            res[i] = list.get(i);
        }

        return res;
    }

    int[] dfs(int r, int c, int n, int m, int[][] land){

        int er = 0, ec = 0;

        for(int i = r; i < n; i++){
            if(land[i][c] == 0) break;

            er = i;
        }

        for(int i = c; i < m; i++){
            if(land[r][i] == 0) break;

            ec = i;
        }

        for(int i = r; i <= er; i++){
            for(int j = c; j <= ec; j++){
                land[i][j] = 0;
            }
        }

        return new int[]{r, c, er, ec};
    }
}