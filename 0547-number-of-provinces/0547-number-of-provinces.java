class Solution {
    public void bfs(int u,boolean[] vis,int[][] grid,int v){
        Queue<Integer> q = new LinkedList<>();
        vis[u] = true;
        q.add(u);
        while(!q.isEmpty()){
            int a = q.poll();
            for(int i = 0 ; i < v ; i++){
                if(grid[a][i] == 1 && !vis[i]){
                    q.add(i);
                    vis[i] = true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int v = isConnected.length;
        boolean[] vis = new boolean[v];
        int count = 0;
        for(int i = 0 ; i < v ; i++){
            if(!vis[i]){
                count++;
                bfs(i,vis,isConnected,v);
            }
        }
        return count;
    }
}