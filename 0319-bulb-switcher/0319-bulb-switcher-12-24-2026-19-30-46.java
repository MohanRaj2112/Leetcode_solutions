class Solution {
    public int bulbSwitch(int n) {

//         boolean[] arr = new boolean[n];
//         Arrays.fill(arr , false);

//         int l = 1; 
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n; j++){
//                 if(j % i == 0){
//                     arr[j-1] = !arr[j-1];
//                 }

//             }
            
//         }
//         int count = 0;
//         for(boolean val : arr){
//             if(val == true){
//                 count++;
//             }

//         }
//         return count;

return (int) Math.sqrt(n);
       
    }
}