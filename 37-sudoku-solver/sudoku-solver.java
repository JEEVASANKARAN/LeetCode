class Solution {
    public void solveSudoku(char[][] board) {

        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(board[i][j] != '.'){

                    int num = board[i][j] - '1';
                    int boxNum = (i / 3) * 3 + (j / 3);

                    row[i][num] = true;
                    col[j][num] = true;
                    box[boxNum][num] = true;
                }
            }
        }

        back( 0, 0, board, row, col, box);
    }

    public boolean back(int r, int c, char[][] board, boolean[][] row, boolean[][] col, boolean[][] box){

        if(r == 9) return true;

        int nr = (c == 8) ? r + 1 : r;
        int nc = (c + 1) % 9;
        int boxNum = (r / 3) * 3 + (c / 3);

        if(board[r][c] != '.') return back(nr, nc, board, row, col, box);

        for(int i = 0; i < 9; i++){

            if(row[r][i] || col[c][i] || box[boxNum][i]) continue;

            board[r][c] = (char) (i + '1');
            row[r][i] = true;
            col[c][i] = true;
            box[boxNum][i] = true;

            if(back(nr, nc, board, row, col, box)) return true;

            board[r][c] = '.';
            row[r][i] = false;
            col[c][i] = false;
            box[boxNum][i] = false;            
        }

        return false;
    }
}