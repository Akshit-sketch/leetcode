class Solution {
    public void dfs(List<List<Integer>> rooms,boolean[] keys , int src){
        keys[src] = true;
        for(int x : rooms.get(src)){
            if(!keys[x]){
                dfs(rooms,keys,x);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] keys = new boolean[rooms.size()];
        keys[0] = true;
        for(int i = 0; i < rooms.size() ; i++){
            if(keys[i]){
                dfs(rooms,keys,i);
            }
        }
        for(int i = 0 ; i < rooms.size() ; i++){
            if(!keys[i])return false;
        }
        return true;
    }
}