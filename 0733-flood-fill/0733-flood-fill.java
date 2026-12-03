class Solution {
    public void dfs(int[][] image, int sr , int sc , int color , int starting){
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || image[sr][sc] != starting)return;
        image[sr][sc] = color;
        dfs(image,sr-1,sc,color,starting);
        dfs(image,sr+1,sc,color,starting);
        dfs(image,sr,sc-1,color,starting);
        dfs(image,sr,sc+1,color,starting);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int starting = image[sr][sc];
        if(starting == color)return image;
        dfs(image,sr,sc,color,starting);
        return image;
    }
}