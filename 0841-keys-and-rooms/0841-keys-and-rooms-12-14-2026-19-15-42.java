class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();
        Stack<Integer> s = new Stack<>();

        boolean visited[] = new boolean[n];

        s.add(0);

        visited[0] = true;

        // boolean k = true;
        int key = 0;

        while(!s.isEmpty()){
            int v = s.pop();

           
            for(int i = 0; i < rooms.get(v).size() ; i++){
                 key = rooms.get(v).get(i);

                if(!visited[key]){
                    s.add(key);
                    visited[key] = true;
                }
                
                
            }
            

        }


        for(int i = 0; i < n; i++){
            if(visited[i] != true){
                return false;
            }
        }

        return true;  ///💯✅


        
    }
}