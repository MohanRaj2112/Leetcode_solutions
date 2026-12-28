class Solution {
public int dfs(int[][] grid , int i , int j  ){
    int n = grid.length;
    int m = grid[0].length;

    if(i < 0 || j < 0 || i>= n || j >= m|| grid[i][j] == 0){
        return 0;
    }
    

    grid[i][j] = 0;

     int cnt = 1;

      cnt +=dfs(grid , i - 1 , j );
        cnt += dfs(grid , i + 1 , j );
        cnt += dfs(grid , i , j - 1);
        cnt += dfs(grid , i , j + 1 );

        return cnt;


}

    public int maxAreaOfIsland(int[][] grid) {
        int n  = grid.length;

        int m = grid[0].length;

        if(grid == null || grid.length == 0){
            return 0;
        } 
     

        int max =0;

        for(int i = 0; i < n; i++){

           
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1){
                  

                   int cnt = dfs(grid , i , j);

                  max = Math.max(cnt , max);
                }
        }
        }
        return max;
        
    }
}