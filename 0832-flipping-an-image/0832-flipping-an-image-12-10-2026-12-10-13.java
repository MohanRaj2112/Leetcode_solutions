class Solution {
//    public void reverse(int[] arr){

//    }
//    public void 

    public int[][] flipAndInvertImage(int[][] image) {

        int n  = image.length;
        int m = image[0].length;

        int[][] dummy = new int[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n;j++){
                dummy[i][j] = image[i][n - j - 1];
            }
        }

        for(int i = 0; i < dummy.length; i++){
            for(int j = 0; j < dummy[0].length; j++){
                if(dummy[i][j] == 1){
                    dummy[i][j] = 0;
                }
                else{
                    dummy[i][j] = 1;
                }
            }
        }
        return dummy;
        
    }
}