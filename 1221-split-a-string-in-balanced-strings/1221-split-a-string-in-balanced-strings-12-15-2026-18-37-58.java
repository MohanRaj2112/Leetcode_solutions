class Solution {
    public int balancedStringSplit(String s) {
//         int n = s.length();
        
//          int max = Integer.MIN_VALUE;

       
//         for(int i = 0; i < n; i++){
//             int rc = 0;
//             int lc = 0;
//             int cnt = 0;
           
//             for(int j = i; j < n; j++){

//                 String k = s.substring(i , j+1);
//             if(k.length() >= 2){
//                 for(int p = 0; p < k.length(); p++){
//                     if(k.charAt(p) == 'R'){
//                         rc++;
//                     }
//                     else{
//                         lc++;
//                     }
//                 }
//             }
//             if(rc == lc){
//                 cnt++;
//                 max = Math.max(max,cnt);
//             }




//             }
//         }
//         return max;


        
//     }
// }

int bal = 0;
int max = 0;
for(char ch : s.toCharArray()){
    if(ch == 'R'){
        bal++;
    }
    else{
        bal--;
    }

    if(bal == 0){
        max++;
    }
}
     return max;
    }
}