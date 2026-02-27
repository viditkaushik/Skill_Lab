/*
Question 5: Optimal Resource Allocation (Bitmask DP)

Given N tasks and N workers (N ≤ 20),
assign each worker exactly one task such that total cost is minimized.

Improve brute force O(N!) to O(N * 2^N) using state compression.
*/

import java.util.Arrays;

class Solution {
    public int minCost(int[][] cost) {  
        int n = cost.length;
        int INF = 1 << 30;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, INF);
        dp[0] = 0;  

        for (int mask = 0; mask < (1 << n); mask++) {
            int worker = Integer.bitCount(mask);  
            if (worker == n) continue;
            for (int task = 0; task < n; task++) {
                if ((mask & (1 << task)) == 0) { 
                    int newMask = mask | (1 << task);
                    dp[newMask] = Math.min(dp[newMask], dp[mask] + cost[worker][task]);
                }
            }
        }
        return dp[(1 << n) - 1];
    }
}
