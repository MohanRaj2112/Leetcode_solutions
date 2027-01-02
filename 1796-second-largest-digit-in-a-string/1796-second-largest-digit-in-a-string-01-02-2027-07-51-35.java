class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            int val = s.charAt(i) - '0';
           if(val >= 0  && val <= 9){
                 map.put(val , map.getOrDefault(val , 0) +1);
           }

           
        }
         int max1 = Integer.MIN_VALUE;
         int max2 = Integer.MIN_VALUE;
        for(int num : map.keySet()){
            if(max1 < num){
                max2 = max1;
                max1 = num;
                
            }
            else if(max2 < num){
                max2 = num;
            }
        }
        if(max2 == Integer.MIN_VALUE) return -1;

        
        return max2;
        
    }
}