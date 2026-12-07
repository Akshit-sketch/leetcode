class Node{
    int first;
    int second;
    int third;
    public Node(int first,int second,int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Queue<Node> q = new LinkedList<>();
        boolean[][] vis = new boolean[m][n];
        int[][] dis = new int[m][n];
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ;j++){
                if(mat[i][j] == 0){
                    vis[i][j] = true;
                    q.add(new Node(i,j,0));
                }
            }
        }
        int[] nr = {1,-1,0,0};
        int[] nc = {0,0,1,-1};

        while(!q.isEmpty()){
            int i = q.peek().first;
            int j = q.peek().second;
            int distance = q.peek().third;
            q.remove();
            dis[i][j] = distance;
            for(int a = 0 ; a < 4 ; a++){
                int newrow = i + nr[a];
                int newcol = j + nc[a];
                if(newrow >= 0 && newrow < m && newcol >= 0 && newcol < n && !vis[newrow][newcol]){
                    q.add(new Node(newrow,newcol,distance+1));
                    vis[newrow][newcol] = true;
                }
            }
        }
        return dis;
    }
}