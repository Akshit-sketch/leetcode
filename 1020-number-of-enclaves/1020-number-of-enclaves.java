class Solution {
    public void dfs(int[][] grid , int a, int b){
        if(a < 0 || b < 0 || a >= grid.length || b >= grid[0].length || grid[a][b] == 0)return;
        grid[a][b] = 0;
        dfs(grid,a-1,b);
        dfs(grid,a+1,b);
        dfs(grid,a,b-1);
        dfs(grid,a,b+1);
    }
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        for(int i = 0 ; i < rows ; i++){
            if(grid[i][0] == 1){
                dfs(grid,i,0);
            }
            if(grid[i][columns-1] == 1){
                dfs(grid,i,columns-1);
            }
        }
        for(int j = 0 ; j < columns ; j++){
            if(grid[0][j] == 1){
                dfs(grid,0,j);
            }
            if(grid[rows-1][j] == 1){
                dfs(grid,rows-1,j);
            }
        }
        int count = 0;
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0; j < columns ; j++){
                if(grid[i][j] == 1)count++;
            }
        }
        return count;
    }
}