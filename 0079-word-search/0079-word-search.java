class Solution {
    public boolean dfs(char[][] board,int m , int n ,int i , int j, String word, boolean[][] vis,int index){
        if(index == word.length())return true;
        if(i < 0 || i >= m || j < 0 || j >= n || vis[i][j] || board[i][j] != word.charAt(index))return false;
        vis[i][j] = true;
        index++;
        boolean found = dfs(board,m,n,i-1,j,word,vis,index) || dfs(board,m,n,i+1,j,word,vis,index) || dfs(board,m,n,i,j-1,word,vis,index) || dfs(board,m,n,i,j+1,word,vis,index);
        vis[i][j] = false;
        return found;
    }
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];
        int index = 0;
        for(int i = 0; i < m ; i++){
            for(int j = 0 ; j < n ;j++){
                if(board[i][j] == word.charAt(0)){
                    if(dfs(board,m,n,i,j,word,vis,index))return true;
                }
            }
        }
        return false;
    }
}