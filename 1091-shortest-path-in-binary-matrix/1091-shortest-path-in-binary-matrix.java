class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] != 0 || grid[n-1][n-1] != 0)return -1;
        int[] nr = {1,1,0,1,-1,0,-1,-1};
        int[] nc = {1,0,1,-1,1,-1,0,-1};
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {0,0,1});
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];
            int d = cell[2];
            if(r == n-1 && c == n-1)return d;
            for(int i = 0; i < 8 ; i++){
                int newrow = r + nr[i];
                int newcol = c + nc[i];
                if(newrow < 0 || newrow >= n || newcol < 0 || newcol >= n || grid[newrow][newcol] == 1)continue;
                grid[newrow][newcol] = 1;
                q.add(new int[] {newrow,newcol , d+1});
            }
        }
        return -1;
    }
}