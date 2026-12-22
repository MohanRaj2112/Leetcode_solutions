class Solution {
    public int minDeletion(String s, int k) {
    
    
     int n = s.length();

     Map<Character, Integer> map = new HashMap<>();

     int min = 0;

     for(char ch : s.toCharArray()){
        map.put(ch , map.getOrDefault(ch , 0) +1);
     }

     List<Integer> list = new ArrayList<>();
     for(int num : map.values()){
        list.add(num);
     }
     Collections.sort(list);

     int l = 0;

     while(list.size() > k){
        min += list.remove(0);
      

     }
     return min;





        
    }
}