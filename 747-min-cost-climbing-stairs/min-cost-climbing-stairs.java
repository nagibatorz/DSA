class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int downOne = 0;
        int downTwo = 0;
        for(int i = 2; i <= n; i++){
            int current = Math.min(downOne + cost[i - 1], downTwo + cost[i - 2]);
            downTwo = downOne;
            downOne = current;
        }
        return downOne;
    }
}
