class Solution {
    public int maxIncreaseKeepingSkyline(int[][] arr) {

        int n  = arr.length;
        int m = arr[0].length;

        int[] rm = new int[n];
        int[] cm = new int[n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                
                rm[i] = Math.max(arr[i][j] , rm[i]);
                cm[i] = Math.max(arr[j][i] , cm[i]);
            }
        }

        int count =  0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                int fv = Math.min(rm[i] , cm[j]);

                count += (fv - arr[i][j]); 
            }
        }
        return count;
        
    }
}