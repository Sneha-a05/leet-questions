import java.util.*;

class Solution {
    int[] dp;
    int n;
    List<List<Integer>> adjList;
    int[] score;
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        adjList = new ArrayList<>();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) adjList.add(new ArrayList<>());
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, indegree, new ArrayList<>());
    }

    int solve(int mask, int[] indegree, List<Integer> visitOrder) {
        if (mask == (1 << n) - 1) {
            // We visited all the nodes, there's nothing else to do.
            // return 0 as the max score starting from this state.
            return 0;
        }
        if (dp[mask] != -1) return dp[mask];

        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0 && (mask & (1 << i)) == 0) {
                // try visiting i
                int newMask = mask | 1 << i;
                visitOrder.add(i);
                for (int edge: adjList.get(i)) indegree[edge]--;
                int scoreFromVisit = score[i] * (Integer.bitCount(mask) + 1);
                ans = Math.max(ans, scoreFromVisit + solve(newMask, indegree, visitOrder));
                // backtrack the state not to affect the rest of the computations
                visitOrder.removeLast();
                for (int edge: adjList.get(i)) {
                    indegree[edge]++;
                }
            }
        }
        dp[mask] = ans;
        return ans;
    }
}