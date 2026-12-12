import java.util.*;

class Solution {

    public int fib(int n) {

        int[] mem = new int[n + 1];

        Arrays.fill(mem, -1);

        return solve(n, mem);
    }

    public int solve(int n, int[] mem) {

        if (mem[n] != -1) {
            return mem[n];
        }

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        int res = solve(n - 1, mem) + solve(n - 2, mem);

        mem[n] = res;

        return res;
    }
}