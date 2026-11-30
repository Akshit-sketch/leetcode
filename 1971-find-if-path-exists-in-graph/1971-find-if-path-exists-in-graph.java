class Solution {
    public boolean pookie(int n, List<List<Integer>> adj , int s, int d, boolean[] vis){
        if(s == d)return true;
        vis[s] = true;
        for(int x : adj.get(s)){
            if(!vis[x]){
                if(pookie(n,adj,x,d,vis))return true;
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] vis = new boolean[n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n ; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return pookie(n,adj,source , destination, vis);
    }
}