class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

//         long count = 0;
        
//         for(int i = 0; i < n; i++){
//             int min = Integer.MAX_VALUE;
//             int max = Integer.MIN_VALUE;

//             for(int j = i; j < n; j++){
//                 max = Math.max(max , nums[j]);
//                 min = Math.min(min , nums[j]);
                
//                 count += max - min;

//             }
//         }
//         return count;
//     }
// }


int[] dp1 = new int[n];
int[] dp2 = new int[n];

long count = 0;

for(int i = 0; i < n; i++){
    for(int j = i; j < n; j++){

        if(i == j){
            dp1[j] = nums[i];
            dp2[j] = nums[i];
        }
        else{
            dp1[j] = Math.max(dp1[j - 1] ,  nums[j]);
            dp2[j] = Math.min(dp2[j - 1] , nums[j]);
        }
        count += dp1[j] - dp2[j];
    }
}
          return count;
    }
}
