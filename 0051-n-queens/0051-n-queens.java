class Solution {
    public boolean isSafeQueen(char[][] board , int row, int col ,int n){
        // horizontal
        for(int i = 0 ; i < n ; i++){
            if(board[row][i] == 'Q')return false;
        }
        // vertical
        for(int i = 0 ; i < n ; i++){
            if(board[i][col] == 'Q')return false;
        }
        // top - left
        for(int i = row , j = col ; i >= 0 && j >= 0 ; i-- , j--){
            if(board[i][j] == 'Q')return false;
        }

        // top - right
        for(int i = row , j = col ; i >= 0 && j < n ; i--, j++){
            if(board[i][j] == 'Q')return false;
        }
        return true;
    }
    public void queens( List<List<String>> res ,char[][] board, int row , int n){
        if(row == n){
            List<String> copy = new ArrayList<>();
            for(char[] r : board){
                copy.add(new String(r));
            }
            res.add(copy);
            return;
        }
        for(int col = 0 ; col < n ; col++){
            if(isSafeQueen(board,row,col,n)){
                board[row][col] = 'Q';
                queens(res,board,row+1,n);
                board[row][col] = '.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char board[][] = new char[n][n];
        for(char[] r : board){
            Arrays.fill(r,'.');
        }
        queens(res,board,0,n);
        return res;
    }
}