class Solution {

    public int fib(int n){

     int[] mem = new int[n+1];
    Arrays.fill(mem , -1);
    return sol(n , mem);

    }

    public int sol(int n ,int[] mem) {

        if(mem[n] != -1){
            return mem[n];
        }

        if(n == 0){
            mem[0] = 0;
            return 0;
        }
        if(n ==1){
           mem[1] = 1;
           return 1;
        }
        int res =sol(n -1 , mem) + sol(n - 2 , mem);
        mem[n] = res;
        return res;
        
    }

}