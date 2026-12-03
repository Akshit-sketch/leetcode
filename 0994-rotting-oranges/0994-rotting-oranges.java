class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int fresh = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j] == 1)fresh++;
            }
        }
        if(fresh == 0)return 0;
        int min = 0;
        int[] delrow = {1,-1,0,0};
        int[] delcolumn = {0,0,1,-1};
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            for(int i = 0 ; i < size ; i++){
                int[] cell = q.poll();
                int r = cell[0];
                int c = cell[1];
                for(int j = 0 ; j < 4 ; j++){
                    int row = r + delrow[j];
                    int col = c + delcolumn[j];
                    if(row >= 0 && row < n && col >= 0 && col < m && grid[row][col] == 1){
                        grid[row][col] = 2;
                        q.add(new int[]{row,col});
                        fresh--;
                    }
                }
            }
            min++;
        }
        return fresh == 0 ? min : -1;
    }
}