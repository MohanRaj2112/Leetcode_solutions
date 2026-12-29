class Solution {
    public int dfs(int[][] grid , int i , int j){

        int r = grid.length;
        int c = grid[0].length;
        
        if(i < 0 || j < 0 || i >= r || j >= c || grid[i][j] == 0 ){
            return 0;
        }
         int cn = grid[i][j];
        grid[i][j] = 0;
       

        cn += dfs(grid , i -1 , j);
        cn += dfs(grid , i + 1 , j);
        cn +=  dfs(grid , i , j + 1);
        cn += dfs(grid , i , j - 1);

        return cn;


        
    }

    public int findMaxFish(int[][] grid) {
        
        int n = grid.length;

        int m = grid[0].length;

        if(grid.length == 0 || grid == null){
            return 0;
        }

        int max = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(grid[i][j] > 0){
                    
                   int cn = dfs(grid , i , j);
                   max = Math.max(cn , max);

                }
            }
        }
        return max;
    }
}