class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String , Integer> map = new HashMap<>();

        for(String s : arr){
            map.put(s  , map.getOrDefault(s , 0) +1);
        }

        int cnt = 0;
        List<String> li = new ArrayList<>();

        for(String val : arr){
            int num = map.get(val);
            if(num == 1){
              cnt++;
            }

            if(cnt == k){
                return val;
            }
        }
       return "";
      
        

        
    }
}