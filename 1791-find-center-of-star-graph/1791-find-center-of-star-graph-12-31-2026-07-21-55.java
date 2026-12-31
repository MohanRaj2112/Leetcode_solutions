class Solution {
    public int findCenter(int[][] edges) {

        int n = edges.length;
        int m = edges[0].length;

        Map<Integer,Integer> map = new HashMap<>();

        for(int[] arr : edges){
            for(int i = 0; i < arr.length ; i++){
                map.put(arr[i] , map.getOrDefault(arr[i] , 0) +1);
            }
        }

        int res = 0;

        for(int num : map.keySet()){
            if(map.get(num) == n){
                res = num;
            }
        }
        return res;




    }
}