class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length; j++){
                if(grid[i][j] == 1)fresh++;
                else if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
            }
        }
        int[] nr = {0,0,1,-1};
        int[] nc = {1,-1,0,0};
        int time = 0;
        while(!q.isEmpty()){
            int size = q.size();
            boolean flag = false;
            for(int i = 0 ; i < size ; i++){
                int[] rotten = q.poll();
                int a = rotten[0];
                int b = rotten[1];
                for(int j = 0 ; j < 4 ; j++){
                    int newrow = nr[j] + a;
                    int newcol = nc[j] + b;
                    if(newrow < 0 || newrow >= m || newcol < 0 || newcol >= n || grid[newrow][newcol] != 1)continue;
                    q.add(new int[]{newrow,newcol});
                    grid[newrow][newcol] = 2;
                    flag = true;
                    fresh--;
                }
            }
            if(flag)time++;
        }
        return fresh == 0 ? time : -1;
    }
}