class Solution {
    public void dfs(char[][] board, int m , int n, boolean[][] vis, int sr , int sc){
        if(sr < 0 || sr >= m || sc < 0 ||sc >= n || board[sr][sc] != 'O' || vis[sr][sc])return;
        vis[sr][sc] = true;
        dfs(board,m,n,vis,sr-1,sc);
        dfs(board,m,n,vis,sr+1,sc);
        dfs(board,m,n,vis,sr,sc-1);
        dfs(board,m,n,vis,sr,sc+1);
    }
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];

        for(int i = 0 ; i < m ; i++){
            if(board[i][0] == 'O' && !vis[i][0]){
                dfs(board,m,n,vis,i,0);
            }
            if(board[i][n-1] == 'O' && !vis[i][n-1]){
                dfs(board,m,n,vis,i,n-1);
            }
        }

        for(int i = 0 ; i < n ; i++){
            if(board[0][i] == 'O' && !vis[0][i]){
                dfs(board,m,n,vis,0,i);
            }
            if(board[m-1][i] == 'O' && !vis[m-1][i]){
                dfs(board,m,n,vis,m-1,i);
            }
        }
        for(int i = 0 ; i < m ; i++){
            for(int j = 0; j < n ; j++){
                if(board[i][j] == 'O' && !vis[i][j]){
                    board[i][j] = 'X';
                }
            }
        }
    }
}