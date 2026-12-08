class Solution { // 1-D DP approach
    public int climbStairs(int n) {
        if(n <= 2) return n;
        int prev1 = 2, prev2 = 1;
        for(int i = 3; i <= n; i++){
            int newComb = prev1 + prev2;
            prev2 = prev1;
            prev1 = newComb;
        }
        return prev1;
    }
}